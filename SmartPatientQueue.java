
package medicarex.queue;

import java.util.PriorityQueue;
import java.util.Comparator;

public class SmartPatientQueue {

    private int nextToken = 1;
    private int currentToken = 0;

    private final int consultationTime = 15;

    // Patient entry
    private static class QueueEntry {

        int token;
        String patientName;
        boolean emergency;

        QueueEntry(int token, String patientName, boolean emergency) {
            this.token = token;
            this.patientName = patientName;
            this.emergency = emergency;
        }
    }

    // Emergency patients get priority.
    // Normal patients are served in token order.
    private PriorityQueue<QueueEntry> patientQueue =
            new PriorityQueue<>(
                Comparator.comparing((QueueEntry p) -> !p.emergency)
                          .thenComparingInt(p -> p.token)
            );

    // Add patient and generate automatic token
    public void addPatient(String patientName, boolean emergency) {

        int token = nextToken++;

        patientQueue.add(
            new QueueEntry(token, patientName, emergency)
        );

        System.out.println("Patient added successfully!");
        System.out.println("Generated Token: " + token);
    }

    // Call the next patient
    public void callNextPatient() {

        if (patientQueue.isEmpty()) {
            System.out.println("No patients waiting!");
            return;
        }

        QueueEntry patient = patientQueue.poll();

        currentToken = patient.token;

        System.out.println("Now Calling Token: " + currentToken);
        System.out.println("Patient Name: " + patient.patientName);
    }

    // Display waiting patients
    public void displayQueue() {

        if (patientQueue.isEmpty()) {
            System.out.println("Patient queue is empty!");
            return;
        }

        PriorityQueue<QueueEntry> copy =
                new PriorityQueue<>(patientQueue);

        System.out.println("Current Token: " + currentToken);
        System.out.println("Waiting Patient Queue:");

        while (!copy.isEmpty()) {

            QueueEntry patient = copy.poll();

            System.out.println(
                "Token: " + patient.token
                + " | Name: " + patient.patientName
                + " | Emergency: " + patient.emergency
            );
        }
    }

    // Estimate waiting time for a token
    public void estimateWaitingTime(int token) {

        PriorityQueue<QueueEntry> copy =
                new PriorityQueue<>(patientQueue);

        int patientsAhead = 0;
        boolean found = false;

        while (!copy.isEmpty()) {

            QueueEntry patient = copy.poll();

            if (patient.token == token) {
                found = true;
                break;
            }

            patientsAhead++;
        }

        if (found) {
            int waitingTime = patientsAhead * consultationTime;

            System.out.println("Patients Ahead: " + patientsAhead);
            System.out.println("Estimated Waiting Time: "
                    + waitingTime + " minutes");
        } else {
            System.out.println("Token not found in waiting queue!");
        }
    }
}

