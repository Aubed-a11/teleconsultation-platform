package com.teleconsult.notification;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import java.util.Map;
@Component
public class AppointmentCreatedConsumer {
 private final NotificationRepository repo; private final NotificationMessageFactory factory;
 public AppointmentCreatedConsumer(NotificationRepository repo,NotificationMessageFactory factory){this.repo=repo;this.factory=factory;}
 // Observer pattern: this consumer reacts to domain events published on Kafka.
 @KafkaListener(topics={"appointment.created","appointment.status.changed"},groupId="notification-service")
 public void consume(Map<String,Object> event,@Header(KafkaHeaders.RECEIVED_KEY) String key){
   NotificationLog notification=factory.create(event,key);repo.save(notification);
   System.out.println("[NOTIFICATION DEMO] "+notification.getMessage());
 }
}
