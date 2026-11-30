
package medicarex.service;

import medicarex.model.Appointment;
import medicarex.data.HospitalData;

public class AppointmentService {

    // Book an appointment
    public void bookAppointment(Appointment appointment) {

        int patientId = appointment.getPatientId();
        int doctorId = appointment.getDoctorId();

        if (!HospitalData.patientMap.containsKey(patientId)) {
            System.out.println("Patient not found!");
            return;
        }

        if (!HospitalData.doctorMap.containsKey(doctorId)) {
            System.out.println("Doctor not found!");
            return;
        }

        HospitalData.appointments.add(appointment);

        System.out.println("Appointment booked successfully!");
    }

    // Display all appointments
    public void displayAllAppointments() {

        if (HospitalData.appointments.isEmpty()) {
            System.out.println("No appointments available.");
            return;
        }

        for (Appointment appointment : HospitalData.appointments) {
            appointment.displayAppointmentDetails();
            System.out.println("-------------------------");
        }
    }

    // Cancel an appointment
    public void cancelAppointment(int appointmentId) {

        for (Appointment appointment : HospitalData.appointments) {

            if (appointment.getAppointmentId() == appointmentId
                    && appointment.getStatus().equals("Scheduled")) {

                appointment.setStatus("Cancelled");
                System.out.println("Appointment cancelled successfully!");
                return;
            }
        }

        System.out.println("Active appointment not found!");
    }
}
