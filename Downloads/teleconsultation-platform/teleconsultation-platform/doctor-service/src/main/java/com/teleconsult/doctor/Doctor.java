package com.teleconsult.doctor;
import jakarta.persistence.*;
@Entity @Table(name="doctors")
public class Doctor {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String fullName;
 @Column(nullable=false) private String specialty;
 private String description;
 private String email;
 private String availability;
 protected Doctor(){}
 public Doctor(String n,String s,String d,String e,String a){fullName=n;specialty=s;description=d;email=e;availability=a;}
 public Long getId(){return id;} public String getFullName(){return fullName;}
 public String getSpecialty(){return specialty;} public String getDescription(){return description;}
 public String getEmail(){return email;} public String getAvailability(){return availability;}
 public void update(String n,String s,String d,String e,String a){fullName=n;specialty=s;description=d;email=e;availability=a;}
}
