
package medicarex.service;

import medicarex.model.Bill;
import medicarex.data.HospitalData;

public class BillingService {

    // Generate a bill
    public void generateBill(Bill bill) {

        int patientId = bill.getPatientId();

        if (!HospitalData.patientMap.containsKey(patientId)) {
            System.out.println("Patient not found! Cannot generate bill.");
            return;
        }

        HospitalData.bills.add(bill);

        System.out.println("Bill generated successfully!");
        bill.displayBillDetails();
    }

    // Search bill using ID
    public void searchBill(int billId) {

        for (Bill bill : HospitalData.bills) {

            if (bill.getBillId() == billId) {
                bill.displayBillDetails();
                return;
            }
        }

        System.out.println("Bill not found!");
    }

    // Mark bill as paid
    public void markBillAsPaid(int billId) {

        for (Bill bill : HospitalData.bills) {

            if (bill.getBillId() == billId) {

                bill.setPaymentStatus("Paid");

                System.out.println("Payment completed successfully!");
                return;
            }
        }

        System.out.println("Bill not found!");
    }

    // Display all bills
    public void displayAllBills() {

        if (HospitalData.bills.isEmpty()) {
            System.out.println("No billing records available.");
            return;
        }

        for (Bill bill : HospitalData.bills) {
            bill.displayBillDetails();
            System.out.println("-------------------------");
        }
    }
}

