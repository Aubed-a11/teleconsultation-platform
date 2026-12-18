package com.teleconsult.appointment.domain;
import java.util.Locale;
public enum AppointmentStatus {
  EN_ATTENTE, CONFIRME, ANNULE, TERMINE;
  public AppointmentStatus transitionTo(String target) {
    AppointmentStatus next;
    try { next = AppointmentStatus.valueOf(target.trim().toUpperCase(Locale.ROOT)); }
    catch (Exception ex) { throw new IllegalArgumentException("Statut de rendez-vous inconnu: " + target); }
    boolean allowed = switch (this) {
      case EN_ATTENTE -> next == CONFIRME || next == ANNULE;
      case CONFIRME -> next == ANNULE || next == TERMINE;
      case ANNULE, TERMINE -> false;
    };
    if (!allowed) throw new IllegalStateException("Transition interdite: " + this + " -> " + next);
    return next;
  }
}
