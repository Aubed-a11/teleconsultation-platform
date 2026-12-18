package com.teleconsult.notification;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/notifications") 
public class NotificationController {
 private final NotificationRepository repo;
 public NotificationController(NotificationRepository r){repo=r;}
 @GetMapping public List<NotificationLog> all(){return repo.findAll();}
}



