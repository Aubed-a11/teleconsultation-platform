package com.teleconsult.appointment;
public record AppointmentEvent(String event,Long appointmentId,Long patientId,Long doctorId,
 String date,String time,String status) {}
