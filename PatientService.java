
package medicarex.service;

import medicarex.model.Patient;
import medicarex.data.HospitalData;

public class PatientService {

    // Register a new patient
    public void registerPatient(Patient patient) {

        int id = patient.getPatientId();

        if (HospitalData.patientIds.contains(id)) {
            System.out.println("Patient ID already exists!");
            return;
        }

        HospitalData.patients.add(patient);
        HospitalData.patientMap.put(id, patient);
        HospitalData.patientIds.add(id);

        System.out.println("Patient registered successfully!");
    }

    // Search patient using ID
    public void searchPatient(int id) {

        Patient patient = HospitalData.patientMap.get(id);

        if (patient != null) {
            patient.displayPatientDetails();
        } else {
            System.out.println("Patient not found!");
        }
    }

    // Display all patients
    public void displayAllPatients() {

        if (HospitalData.patients.isEmpty()) {
            System.out.println("No patient records available.");
            return;
        }

        for (Patient patient : HospitalData.patients) {
            patient.displayPatientDetails();
            System.out.println("-------------------------");
        }
    }
}
