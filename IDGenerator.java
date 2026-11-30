
package medicarex.util;

public class IDGenerator {

    private static int patientId = 1001;
    private static int doctorId = 201;
    private static int appointmentId = 301;
    private static int billId = 401;

    public static int generatePatientId() {
        return patientId++;
    }

    public static int generateDoctorId() {
        return doctorId++;
    }

    public static int generateAppointmentId() {
        return appointmentId++;
    }

    public static int generateBillId() {
        return billId++;
    }
}
