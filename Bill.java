
package medicarex.model;

public class Bill {

    private int billId;
    private int patientId;
    private double consultationFee;
    private double treatmentCharges;
    private double totalAmount;
    private String paymentStatus;

    // Constructor
    public Bill(int billId, int patientId,
                double consultationFee, double treatmentCharges) {

        this.billId = billId;
        this.patientId = patientId;
        this.consultationFee = consultationFee;
        this.treatmentCharges = treatmentCharges;

        this.totalAmount = consultationFee + treatmentCharges;
        this.paymentStatus = "Unpaid";
    }

    // Getters
    public int getBillId() {
        return billId;
    }

    public int getPatientId() {
        return patientId;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public double getTreatmentCharges() {
        return treatmentCharges;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    // Update payment status
    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    // Display bill details
    public void displayBillDetails() {

        System.out.println("Bill ID: " + billId);
        System.out.println("Patient ID: " + patientId);
        System.out.println("Consultation Fee: Rs. " + consultationFee);
        System.out.println("Treatment Charges: Rs. " + treatmentCharges);
        System.out.println("Total Amount: Rs. " + totalAmount);
        System.out.println("Payment Status: " + paymentStatus);
    }
}
