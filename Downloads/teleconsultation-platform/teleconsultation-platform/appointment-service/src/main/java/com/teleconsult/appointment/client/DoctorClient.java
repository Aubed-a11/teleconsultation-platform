package com.teleconsult.appointment.client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
@FeignClient(name="doctor-service", url="${services.doctor.url:http://localhost:8082}")
public interface DoctorClient {
  @GetMapping("/api/doctors/{id}") DoctorResponse getDoctor(@PathVariable("id") Long id);
  record DoctorResponse(Long id, String fullName, String specialty, String description, String email, String availability) {}
}
