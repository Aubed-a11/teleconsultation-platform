package com.teleconsult.ai.api;
import com.teleconsult.ai.application.AssistantService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/ai")
public class AiAssistantController {
 private final AssistantService assistant;
 public AiAssistantController(AssistantService assistant){this.assistant=assistant;}
 public record AskRequest(@NotBlank String question){}
 public record AskResponse(String answer,String disclaimer){}
 @PostMapping("/assistant") public AskResponse ask(@Valid @RequestBody AskRequest request){return new AskResponse(assistant.answer(request.question()),"Assistant informatif uniquement : ne remplace pas un professionnel de santé et ne fournit pas de diagnostic.");}
}
