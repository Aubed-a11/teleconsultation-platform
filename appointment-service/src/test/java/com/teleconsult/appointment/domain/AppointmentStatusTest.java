package com.teleconsult.appointment.domain;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class AppointmentStatusTest {
 @Test void pendingCanBeConfirmed(){assertEquals(AppointmentStatus.CONFIRME,AppointmentStatus.EN_ATTENTE.transitionTo("CONFIRME"));}
 @Test void pendingCanBeCancelled(){assertEquals(AppointmentStatus.ANNULE,AppointmentStatus.EN_ATTENTE.transitionTo("ANNULE"));}
 @Test void completedAppointmentCannotBeReopened(){assertThrows(IllegalStateException.class,()->AppointmentStatus.TERMINE.transitionTo("CONFIRME"));}
 @Test void unknownStatusIsRejected(){assertThrows(IllegalArgumentException.class,()->AppointmentStatus.EN_ATTENTE.transitionTo("UNKNOWN"));}
}
