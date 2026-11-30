
package medicarex.queue;

import java.util.Queue;
import java.util.LinkedList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

import medicarex.model.Patient;
import medicarex.model.Appointment;
import medicarex.data.HospitalData;

public class CancelledSlotManager {

    // Patient waiting-list entry
    private static class WaitingEntry {
        int patientId;
        int doctorId;
        String preferredDate;

        WaitingEntry(int patientId, int doctorId, String preferredDate) {
            this.patientId = patientId;
            this.doctorId = doctorId;
            this.preferredDate = preferredDate;
        }
    }

    // Waiting list
    private Queue<WaitingEntry> waitingList = new LinkedList<>();

    // Store cancelled slots already processed
    private HashSet<Integer> processedSlots = new HashSet<>();

    // Add patient to waiting list
    public void addToWaitingList(int patientId, int doctorId,
                                 String preferredDate) {

        if (!HospitalData.patientMap.containsKey(patientId)) {
            System.out.println("Patient not found!");
            return;
        }

        if (!HospitalData.doctorMap.containsKey(doctorId)) {
            System.out.println("Doctor not found!");
            return;
        }

        waitingList.add(
            new WaitingEntry(patientId, doctorId, preferredDate)
        );

        System.out.println("Patient added to waiting list successfully!");
    }

    // Display waiting list
    public void displayWaitingList() {

        if (waitingList.isEmpty()) {
            System.out.println("Waiting list is empty!");
            return;
        }

        for (WaitingEntry entry : waitingList) {

            Patient patient =
                HospitalData.patientMap.get(entry.patientId);

            System.out.println("Patient: " + patient.getName());
            System.out.println("Patient ID: " + entry.patientId);
            System.out.println("Doctor ID: " + entry.doctorId);
            System.out.println("Preferred Date: " + entry.preferredDate);
            System.out.println("-------------------------");
        }
    }

    // Allocate cancelled appointment slots
    public void allocateCancelledSlots(Scanner sc) {

        for (Appointment cancelled : HospitalData.appointments) {

            int slotId = cancelled.getAppointmentId();

            if (!cancelled.getStatus().equals("Cancelled")
                    || processedSlots.contains(slotId)) {
                continue;
            }

            System.out.println("\nCancelled slot detected!");
            System.out.println("Doctor ID: " + cancelled.getDoctorId());
            System.out.println("Date: " + cancelled.getAppointmentDate());
            System.out.println("Time: " + cancelled.getAppointmentTime());

            ArrayList<WaitingEntry> remaining = new ArrayList<>();
            boolean allocated = false;

            int size = waitingList.size();

            for (int i = 0; i < size; i++) {

                WaitingEntry entry = waitingList.poll();

                boolean eligible =
                    entry.doctorId == cancelled.getDoctorId()
                    && entry.preferredDate.equals(
                        cancelled.getAppointmentDate()
                    );

                if (!eligible || allocated) {
                    remaining.add(entry);
                    continue;
                }

                Patient patient =
                    HospitalData.patientMap.get(entry.patientId);

                System.out.println("\nSlot offered to: "
                        + patient.getName());

                System.out.print("Accept this appointment? (yes/no): ");

                String response = sc.nextLine().trim();

                if (response.equalsIgnoreCase("yes")) {

                    int newId = 1;

                    for (Appointment a : HospitalData.appointments) {
                        if (a.getAppointmentId() >= newId) {
                            newId = a.getAppointmentId() + 1;
                        }
                    }

                    Appointment newAppointment = new Appointment(
                        newId,
                        entry.patientId,
                        cancelled.getDoctorId(),
                        cancelled.getAppointmentDate(),
                        cancelled.getAppointmentTime()
                    );

                    HospitalData.appointments.add(newAppointment);

                    System.out.println("Appointment confirmed successfully!");
                    allocated = true;

                } else {
                    System.out.println("Slot rejected. Checking next patient...");
                    remaining.add(entry);
                }
            }

            waitingList.addAll(remaining);
            processedSlots.add(slotId);

            if (!allocated) {
                System.out.println("No eligible patient accepted this slot.");
            }
        }
    }
}
