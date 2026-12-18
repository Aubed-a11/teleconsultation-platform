package com.teleconsult.appointment;
import com.teleconsult.appointment.client.DoctorClient;
import com.teleconsult.appointment.strategy.MeetingLinkStrategy;
import com.teleconsult.appointment.domain.AppointmentStatus;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.*;
import java.util.List;
@Service
public class AppointmentApplicationService {
 private final AppointmentRepository repository; private final DoctorClient doctorClient;
 private final MeetingLinkStrategy meetingLinkStrategy; private final KafkaTemplate<String,Object> kafka;
 public AppointmentApplicationService(AppointmentRepository repository, DoctorClient doctorClient, MeetingLinkStrategy meetingLinkStrategy, KafkaTemplate<String,Object> kafka){this.repository=repository;this.doctorClient=doctorClient;this.meetingLinkStrategy=meetingLinkStrategy;this.kafka=kafka;}
 public List<Appointment> findAll(){return repository.findAll();}
 @Transactional public Appointment create(Long patientId,Long doctorId,LocalDate date,LocalTime time){
   if(patientId==null || doctorId==null || date==null || time==null) throw new IllegalArgumentException("Tous les champs du rendez-vous sont obligatoires");
   // OpenFeign: synchronous validation against Doctor Service before persisting.
   doctorClient.getDoctor(doctorId);
   if(repository.existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNot(doctorId,date,time,AppointmentStatus.ANNULE)) throw new IllegalStateException("Ce créneau est déjà réservé");
   Appointment a=repository.save(new Appointment(patientId,doctorId,date,time));
   a.setMeetingUrl(meetingLinkStrategy.createLink(a.getId()));
   a=repository.save(a);
   kafka.send("appointment.created",String.valueOf(a.getId()),new AppointmentEvent("APPOINTMENT_CREATED",a.getId(),a.getPatientId(),a.getDoctorId(),a.getAppointmentDate().toString(),a.getAppointmentTime().toString(),a.getStatus()));
   return a;
 }
 @Transactional public Appointment changeStatus(Long id,String target){Appointment a=repository.findById(id).orElseThrow(()->new java.util.NoSuchElementException("Rendez-vous introuvable"));a.transitionTo(target);Appointment saved=repository.save(a);kafka.send("appointment.status.changed",String.valueOf(saved.getId()),new AppointmentEvent("APPOINTMENT_STATUS_CHANGED",saved.getId(),saved.getPatientId(),saved.getDoctorId(),saved.getAppointmentDate().toString(),saved.getAppointmentTime().toString(),saved.getStatus()));return saved;}
}
