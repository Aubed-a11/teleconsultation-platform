package com.teleconsult.appointment;
import jakarta.persistence.*;
import java.time.*;
import com.teleconsult.appointment.domain.AppointmentStatus;
@Entity @Table(name="appointments")
public class Appointment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private Long patientId; private Long doctorId;
 private LocalDate appointmentDate; private LocalTime appointmentTime;
 @Enumerated(EnumType.STRING) private AppointmentStatus status; private String meetingUrl;
 protected Appointment(){}
 public Appointment(Long p,Long d,LocalDate date,LocalTime time){patientId=p;doctorId=d;appointmentDate=date;appointmentTime=time;status=AppointmentStatus.EN_ATTENTE;}
 public Long getId(){return id;} public Long getPatientId(){return patientId;} public Long getDoctorId(){return doctorId;}
 public LocalDate getAppointmentDate(){return appointmentDate;} public LocalTime getAppointmentTime(){return appointmentTime;}
 public String getStatus(){return status.name();} public String getMeetingUrl(){return meetingUrl;}
 public void transitionTo(String target){status=status.transitionTo(target);}
 public void setMeetingUrl(String u){meetingUrl=u;}
}
