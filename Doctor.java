
package medicarex.model;

public class Doctor {

    private int doctorId;
    private String name;
    private String specialization;
    private String phoneNumber;
    private double consultationFee;

    // Constructor
    public Doctor(int doctorId, String name, String specialization,
                  String phoneNumber, double consultationFee) {

        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.phoneNumber = phoneNumber;
        this.consultationFee = consultationFee;
    }

    // Getters
    public int getDoctorId() {
        return doctorId;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    // Display doctor details
    public void displayDoctorDetails() {
        System.out.println("Doctor ID: " + doctorId);
        System.out.println("Name: " + name);
        System.out.println("Specialization: " + specialization);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Consultation Fee: Rs. " + consultationFee);
    }
}
