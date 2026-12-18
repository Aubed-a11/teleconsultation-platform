package com.teleconsult.auth;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name="users", uniqueConstraints=@UniqueConstraint(columnNames="email"))
public class UserAccount {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Column(nullable=false) private String fullName;
  @Column(nullable=false, unique=true) private String email;
  @Column(nullable=false) private String passwordHash;
  @Column(nullable=false) private String role;
  private Instant createdAt = Instant.now();
  protected UserAccount() {}
  public UserAccount(String n,String e,String p,String r){fullName=n;email=e;passwordHash=p;role=r;}
  public Long getId(){return id;} public String getFullName(){return fullName;}
  public String getEmail(){return email;} public String getPasswordHash(){return passwordHash;}
  public String getRole(){return role;}
}
