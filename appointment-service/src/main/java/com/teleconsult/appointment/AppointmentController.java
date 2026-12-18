package com.teleconsult.appointment;
import org.springframework.web.bind.annotation.*;
import java.time.*;
import java.util.List;
@RestController @RequestMapping("/api/appointments")
public class AppointmentController {
 private final AppointmentApplicationService service;
 public AppointmentController(AppointmentApplicationService service){this.service=service;}
 public record CreateRequest(Long patientId,Long doctorId,LocalDate date,LocalTime time){}
 public record StatusRequest(String status){}
 @GetMapping public List<Appointment> all(){return service.findAll();}
 @PostMapping public Appointment create(@RequestBody CreateRequest r){return service.create(r.patientId(),r.doctorId(),r.date(),r.time());}
 @PatchMapping("/{id}/status") public Appointment status(@PathVariable Long id,@RequestBody StatusRequest r){return service.changeStatus(id,r.status());}
}
