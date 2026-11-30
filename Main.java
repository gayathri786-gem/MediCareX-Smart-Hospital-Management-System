
package medicarex;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import medicarex.model.Patient;
import medicarex.model.Doctor;
import medicarex.model.Appointment;
import medicarex.model.Bill;

import medicarex.data.HospitalData;

import medicarex.service.PatientService;
import medicarex.service.DoctorService;
import medicarex.service.AppointmentService;
import medicarex.service.BillingService;

import medicarex.queue.SmartPatientQueue;
import medicarex.queue.CancelledSlotManager;

import medicarex.util.IDGenerator;
import medicarex.util.InputValidator;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static PatientService patientService = new PatientService();
    static DoctorService doctorService = new DoctorService();
    static AppointmentService appointmentService = new AppointmentService();
    static BillingService billingService = new BillingService();

    static SmartPatientQueue smartQueue = new SmartPatientQueue();
    static CancelledSlotManager slotManager = new CancelledSlotManager();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("          MEDICAREX");
            System.out.println("   HOSPITAL MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Patient Management");
            System.out.println("2. Doctor Management");
            System.out.println("3. Appointment Management");
            System.out.println("4. Billing Management");
            System.out.println("5. Smart Patient Queue");
            System.out.println("6. Cancelled Slot Allocation");
            System.out.println("7. Hospital Reports");
            System.out.println("8. Exit");

            choice = InputValidator.readInt(sc, "Enter your choice: ");

            switch (choice) {
                case 1:
                    patientMenu();
                    break;
                case 2:
                    doctorMenu();
                    break;
                case 3:
                    appointmentMenu();
                    break;
                case 4:
                    billingMenu();
                    break;
                case 5:
                    smartQueueMenu();
                    break;
                case 6:
                    cancelledSlotMenu();
                    break;
                case 7:
                    hospitalReports();
                    break;
                case 8:
                    System.out.println("Thank you for using MediCareX!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        sc.close();
    }

    // PATIENT MANAGEMENT

    public static void patientMenu() {

        int choice;

        do {
            System.out.println("\n--- PATIENT MANAGEMENT ---");
            System.out.println("1. Register Patient");
            System.out.println("2. Search Patient");
            System.out.println("3. Display All Patients");
            System.out.println("4. Back");

            choice = InputValidator.readInt(sc, "Enter choice: ");

            if (choice == 1) {

                registerPatient();

            } else if (choice == 2) {

                int patientId = InputValidator.readInt(sc, "Enter Patient ID: ");

                Patient patient = HospitalData.patientMap.get(patientId);

                if (patient != null) {
                    patient.displayPatientDetails();
                } else {
                    System.out.println("Patient not found!");
                }

            } else if (choice == 3) {

                patientService.displayAllPatients();

            } else if (choice != 4) {

                System.out.println("Invalid choice!");
            }

        } while (choice != 4);
    }

    public static void registerPatient() {

        int id = IDGenerator.generatePatientId();

        System.out.println("\n--- REGISTER PATIENT ---");

        String name = InputValidator.readString(sc, "Enter Name: ");
        int age = InputValidator.readInt(sc, "Enter Age: ");
        String gender = InputValidator.readString(sc, "Enter Gender: ");
        String phone = InputValidator.readString(sc, "Enter Phone Number: ");
        String condition = InputValidator.readString(sc, "Enter Medical Condition: ");

        Patient patient = new Patient(id, name, age, gender, phone, condition);

        patientService.registerPatient(patient);
    }

    // DOCTOR MANAGEMENT

    public static void doctorMenu() {

        int choice;

        do {
            System.out.println("\n--- DOCTOR MANAGEMENT ---");
            System.out.println("1. Register Doctor");
            System.out.println("2. Search Doctor");
            System.out.println("3. Display All Doctors");
            System.out.println("4. Back");

            choice = InputValidator.readInt(sc, "Enter choice: ");

            if (choice == 1) {

                registerDoctor();

            } else if (choice == 2) {

                int doctorId = InputValidator.readInt(sc, "Enter Doctor ID: ");

                Doctor doctor = HospitalData.doctorMap.get(doctorId);

                if (doctor != null) {
                    doctor.displayDoctorDetails();
                } else {
                    System.out.println("Doctor not found!");
                }

            } else if (choice == 3) {

                doctorService.displayAllDoctors();

            } else if (choice != 4) {

                System.out.println("Invalid choice!");
            }

        } while (choice != 4);
    }

    public static void registerDoctor() {

        int id = IDGenerator.generateDoctorId();

        System.out.println("\n--- REGISTER DOCTOR ---");

        String name = InputValidator.readString(sc, "Enter Doctor Name: ");
        String specialization = InputValidator.readString(sc, "Enter Specialization: ");
        String phone = InputValidator.readString(sc, "Enter Phone Number: ");
        double fee = InputValidator.readDouble(sc, "Enter Consultation Fee: ");

        Doctor doctor = new Doctor(id, name, specialization, phone, fee);

        doctorService.registerDoctor(doctor);
    }

    // APPOINTMENT MANAGEMENT

    public static void appointmentMenu() {

        int choice;

        do {
            System.out.println("\n--- APPOINTMENT MANAGEMENT ---");
            System.out.println("1. Book Appointment");
            System.out.println("2. Display All Appointments");
            System.out.println("3. Cancel Appointment");
            System.out.println("4. Back");

            choice = InputValidator.readInt(sc, "Enter choice: ");

            switch (choice) {
                case 1:
                    bookAppointment();
                    break;

                case 2:
                    appointmentService.displayAllAppointments();
                    break;

                case 3:
                    int appointmentId = InputValidator.readInt(sc, "Enter Appointment ID: ");
                    appointmentService.cancelAppointment(appointmentId);
                    break;

                case 4:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);
    }

    public static void bookAppointment() {

        int id = IDGenerator.generateAppointmentId();

        System.out.println("\n--- BOOK APPOINTMENT ---");

        int patientId = InputValidator.readInt(sc, "Enter Patient ID: ");
        int doctorId = InputValidator.readInt(sc, "Enter Doctor ID: ");

        String date = InputValidator.readString(sc, "Enter Appointment Date: ");
        String time = InputValidator.readString(sc, "Enter Appointment Time: ");

        Appointment appointment =
                new Appointment(id, patientId, doctorId, date, time);

        appointmentService.bookAppointment(appointment);
    }

    // BILLING MANAGEMENT

    public static void billingMenu() {

        int choice;

        do {
            System.out.println("\n--- BILLING MANAGEMENT ---");
            System.out.println("1. Generate Bill");
            System.out.println("2. Search Bill");
            System.out.println("3. Mark Bill as Paid");
            System.out.println("4. Display All Bills");
            System.out.println("5. Back");

            choice = InputValidator.readInt(sc, "Enter choice: ");

            switch (choice) {
                case 1:
                    generateBill();
                    break;

                case 2:
                    int billId = InputValidator.readInt(sc, "Enter Bill ID: ");
                    billingService.searchBill(billId);
                    break;

                case 3:
                    int paidBillId = InputValidator.readInt(sc, "Enter Bill ID: ");
                    billingService.markBillAsPaid(paidBillId);
                    break;

                case 4:
                    billingService.displayAllBills();
                    break;

                case 5:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    public static void generateBill() {

        int id = IDGenerator.generateBillId();

        System.out.println("\n--- GENERATE BILL ---");

        int patientId = InputValidator.readInt(sc, "Enter Patient ID: ");
        double consultationFee = InputValidator.readDouble(sc, "Enter Consultation Fee: ");
        double treatmentCharges = InputValidator.readDouble(sc, "Enter Treatment Charges: ");

        Bill bill = new Bill(id, patientId, consultationFee, treatmentCharges);

        billingService.generateBill(bill);
    }

    // SMART PATIENT QUEUE

    public static void smartQueueMenu() {

        int choice;

        do {
            System.out.println("\n--- SMART PATIENT QUEUE ---");
            System.out.println("1. Add Patient to Queue");
            System.out.println("2. Call Next Patient");
            System.out.println("3. Display Waiting Queue");
            System.out.println("4. Estimate Waiting Time");
            System.out.println("5. Back");

            choice = InputValidator.readInt(sc, "Enter choice: ");

            switch (choice) {

                case 1:
                    int patientId = InputValidator.readInt(sc, "Enter Patient ID: ");

                    Patient patient = HospitalData.patientMap.get(patientId);

                    if (patient == null) {
                        System.out.println("Patient not found! Register first.");
                        break;
                    }

                    System.out.println("1. Emergency");
                    System.out.println("2. Normal");

                    int priority = InputValidator.readInt(sc, "Select patient type: ");

                    if (priority == 1) {
                        smartQueue.addPatient(patient.getName(), true);
                    } else if (priority == 2) {
                        smartQueue.addPatient(patient.getName(), false);
                    } else {
                        System.out.println("Invalid selection!");
                    }
                    break;

                case 2:
                    smartQueue.callNextPatient();
                    break;

                case 3:
                    smartQueue.displayQueue();
                    break;

                case 4:
                    int token = InputValidator.readInt(sc, "Enter Token Number: ");
                    smartQueue.estimateWaitingTime(token);
                    break;

                case 5:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    // CANCELLED SLOT ALLOCATION

    public static void cancelledSlotMenu() {

        int choice;

        do {
            System.out.println("\n--- CANCELLED SLOT ALLOCATION ---");
            System.out.println("1. Add Patient to Waiting List");
            System.out.println("2. Display Waiting List");
            System.out.println("3. Allocate Cancelled Slots");
            System.out.println("4. Back");

            choice = InputValidator.readInt(sc, "Enter choice: ");

            switch (choice) {

                case 1:
                    int patientId = InputValidator.readInt(sc, "Enter Patient ID: ");
                    int doctorId = InputValidator.readInt(sc, "Enter Doctor ID: ");
                    String date = InputValidator.readString(sc, "Enter Preferred Date: ");

                    slotManager.addToWaitingList(patientId, doctorId, date);
                    break;

                case 2:
                    slotManager.displayWaitingList();
                    break;

                case 3:
                    slotManager.allocateCancelledSlots(sc);
                    break;

                case 4:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);
    }

    // HOSPITAL REPORTS USING COLLECTIONS

    public static void hospitalReports() {

        int choice;

        do {
            System.out.println("\n--- HOSPITAL REPORTS ---");
            System.out.println("1. Display Summary");
            System.out.println("2. Sort Patients by Name");
            System.out.println("3. Sort Doctors by Name");
            System.out.println("4. Sort Appointments by ID");
            System.out.println("5. Back");

            choice = InputValidator.readInt(sc, "Enter choice: ");

            switch (choice) {

                case 1:
                    System.out.println("\nTotal Patients: " + HospitalData.patients.size());
                    System.out.println("Total Doctors: " + HospitalData.doctors.size());
                    System.out.println("Total Appointments: " + HospitalData.appointments.size());
                    System.out.println("Total Bills: " + HospitalData.bills.size());
                    break;

                case 2:
                    ArrayList<Patient> patientList =
                            new ArrayList<>(HospitalData.patients);

                    Collections.sort(patientList, new Comparator<Patient>() {
                        public int compare(Patient p1, Patient p2) {
                            return p1.getName().compareToIgnoreCase(p2.getName());
                        }
                    });

                    System.out.println("\n--- PATIENTS SORTED BY NAME ---");

                    for (Patient p : patientList) {
                        p.displayPatientDetails();
                    }
                    break;

                case 3:
                    ArrayList<Doctor> doctorList =
                            new ArrayList<>(HospitalData.doctors);

                    Collections.sort(doctorList, new Comparator<Doctor>() {
                        public int compare(Doctor d1, Doctor d2) {
                            return d1.getName().compareToIgnoreCase(d2.getName());
                        }
                    });

                    System.out.println("\n--- DOCTORS SORTED BY NAME ---");

                    for (Doctor d : doctorList) {
                        d.displayDoctorDetails();
                    }
                    break;

                case 4:
                    ArrayList<Appointment> appointmentList =
                            new ArrayList<>(HospitalData.appointments);

                    Collections.sort(appointmentList, new Comparator<Appointment>() {
                        public int compare(Appointment a1, Appointment a2) {
                            return Integer.compare(
                                    a1.getAppointmentId(),
                                    a2.getAppointmentId()
                            );
                        }
                    });

                    System.out.println("\n--- APPOINTMENTS SORTED BY ID ---");

                    for (Appointment a : appointmentList) {
                        a.displayAppointmentDetails();
                    }
                    break;

                case 5:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }
}
