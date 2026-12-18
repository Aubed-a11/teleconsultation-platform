package com.teleconsult.doctor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/doctors")
public class DoctorController {
 private final DoctorRepository repo;
 public DoctorController(DoctorRepository repo){this.repo=repo;}
 public record DoctorRequest(String fullName,String specialty,String description,String email,String availability){}
 @GetMapping public List<Doctor> all(@RequestParam(required=false) String specialty){return repo.findAll(DoctorSpecifications.specialtyContains(specialty));}
 @GetMapping("/{id}") public Doctor one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new java.util.NoSuchElementException("Médecin introuvable"));}
 @PostMapping public Doctor create(@RequestBody DoctorRequest r){return repo.save(new Doctor(r.fullName(),r.specialty(),r.description(),r.email(),r.availability()));}
 @PutMapping("/{id}") public Doctor update(@PathVariable Long id,@RequestBody DoctorRequest r){Doctor d=one(id);d.update(r.fullName(),r.specialty(),r.description(),r.email(),r.availability());return repo.save(d);}
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repo.deleteById(id);}
}
