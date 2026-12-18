package com.teleconsult.appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.*;
import com.teleconsult.appointment.domain.AppointmentStatus;
public interface AppointmentRepository extends JpaRepository<Appointment,Long> {
 boolean existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNot(Long doctorId,LocalDate date,LocalTime time,AppointmentStatus status);
}
