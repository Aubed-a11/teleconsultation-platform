package com.teleconsult.appointment.strategy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
@Component
public class JitsiMeetingLinkStrategy implements MeetingLinkStrategy {
  private final String baseUrl;
  public JitsiMeetingLinkStrategy(@Value("${teleconsultation.meeting.base-url:https://meet.jit.si}") String baseUrl) { this.baseUrl=baseUrl; }
  @Override public String createLink(Long id) { return baseUrl + "/teleconsultation-demo-" + id; }
}
