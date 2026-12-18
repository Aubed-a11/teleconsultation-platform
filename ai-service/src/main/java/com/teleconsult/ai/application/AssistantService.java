package com.teleconsult.ai.application;
import com.teleconsult.ai.infrastructure.LanguageModelPort;
import org.springframework.stereotype.Service;
@Service
public class AssistantService {
 private final LanguageModelPort model;
 public AssistantService(LanguageModelPort model){this.model=model;}
 public String answer(String question){
   if(question==null || question.isBlank()) throw new IllegalArgumentException("La question est obligatoire");
   return model.generate("Tu es un assistant d'information pour une plateforme de téléconsultation.
"+
     "Réponds avec prudence, sans poser de diagnostic, sans prescrire de traitement et en orientant vers un professionnel de santé pour toute décision médicale.
Question : "+question);
 }
}
