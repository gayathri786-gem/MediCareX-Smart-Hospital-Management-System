
package medicarex.service;

import medicarex.model.Doctor;
import medicarex.data.HospitalData;

public class DoctorService {

    // Register a new doctor
    public void registerDoctor(Doctor doctor) {

        int id = doctor.getDoctorId();

        if (HospitalData.doctorMap.containsKey(id)) {
            System.out.println("Doctor ID already exists!");
            return;
        }

        HospitalData.doctors.add(doctor);
        HospitalData.doctorMap.put(id, doctor);

        System.out.println("Doctor registered successfully!");
    }

    // Search doctor using ID
    public void searchDoctor(int id) {

        Doctor doctor = HospitalData.doctorMap.get(id);

        if (doctor != null) {
            doctor.displayDoctorDetails();
        } else {
            System.out.println("Doctor not found!");
        }
    }

    // Display all doctors
    public void displayAllDoctors() {

        if (HospitalData.doctors.isEmpty()) {
            System.out.println("No doctor records available.");
            return;
        }

        for (Doctor doctor : HospitalData.doctors) {
            doctor.displayDoctorDetails();
            System.out.println("-------------------------");
        }
    }
}
