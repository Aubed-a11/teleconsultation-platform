package com.teleconsult.notification;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name="notification_logs")
public class NotificationLog {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String eventName; private String message; private Instant receivedAt=Instant.now();
 protected NotificationLog(){}
 public NotificationLog(String e,String m){eventName=e;message=m;}
 public Long getId(){return id;} public String getEventName(){return eventName;}
 public String getMessage(){return message;} public Instant getReceivedAt(){return receivedAt;}
}
