
package medicarex.data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

import medicarex.model.Patient;
import medicarex.model.Doctor;
import medicarex.model.Appointment;
import medicarex.model.Bill;

public class HospitalData {

    // ArrayLists to store records
    public static ArrayList<Patient> patients = new ArrayList<>();
    public static ArrayList<Doctor> doctors = new ArrayList<>();
    public static ArrayList<Appointment> appointments = new ArrayList<>();
    public static ArrayList<Bill> bills = new ArrayList<>();

    // HashMaps for ID-based retrieval
    public static HashMap<Integer, Patient> patientMap = new HashMap<>();
    public static HashMap<Integer, Doctor> doctorMap = new HashMap<>();

    // HashSet to maintain unique patient IDs
    public static HashSet<Integer> patientIds = new HashSet<>();

}
