package com.teleconsult.notification;
import org.springframework.stereotype.Component;
import java.util.Map;
@Component
public class NotificationMessageFactory {
 public NotificationLog create(Map<String,Object> event,String key){
   String type=String.valueOf(event.getOrDefault("event","APPOINTMENT_EVENT"));
   String message=switch(type){
     case "APPOINTMENT_CREATED" -> "Une nouvelle demande de rendez-vous a été créée (référence "+key+").";
     case "APPOINTMENT_STATUS_CHANGED" -> "Le rendez-vous "+key+" a changé de statut : "+event.getOrDefault("status","inconnu");
     default -> "Événement reçu pour le rendez-vous "+key+" : "+event;
   };
   return new NotificationLog(type,message);
 }
}
