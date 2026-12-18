package com.teleconsult.doctor;
import org.springframework.data.jpa.domain.Specification;
public final class DoctorSpecifications {
 private DoctorSpecifications() {}
 public static Specification<Doctor> specialtyContains(String specialty) {
   return (root, query, cb) -> (specialty == null || specialty.isBlank()) ? cb.conjunction() : cb.like(cb.lower(root.get("specialty")), "%"+specialty.toLowerCase()+"%");
 }
}
