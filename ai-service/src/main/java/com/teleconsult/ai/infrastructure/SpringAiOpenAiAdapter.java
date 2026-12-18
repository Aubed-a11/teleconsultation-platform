package com.teleconsult.ai.infrastructure;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;
@Component
public class SpringAiOpenAiAdapter implements LanguageModelPort {
 private final ChatClient chatClient;
 public SpringAiOpenAiAdapter(ChatClient.Builder builder){this.chatClient=builder.build();}
 @Override public String generate(String prompt){return chatClient.prompt().user(prompt).call().content();}
}
