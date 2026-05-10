
package com.mycompany.smarthealthcaremanagementsystem;
import java.util.Random;
import java.util.ArrayList;
public class HospitalSystem extends Manging {
    Patient patient1;
    public HospitalSystem(Patient patient1, ArrayList<Doctor> doctors, ArrayList<Patient> patients) {
        super(doctors, patients);
        this.patient1 = patient1;
    }
    @Override
    public void addDoctor(Doctor d) {
        doctors.add(d);
    }
    @Override
    public void addPatient(Patient p) {
        patients.add(p);
    }
    public String AssignRandomDoctor(){
        Random doc = new Random();
        int randomIndex = doc.nextInt(doctors.size());
        return doctors.get(randomIndex).getName();
    }
    public Appointment creatAppointment(Patient p , Appointment appointment){
        patient1.bookAppointment(appointment);
        return appointment;
    }
    public void displayAllDoctors(){
        System.out.println("doctors are: ");
        for(Doctor d : doctors){
            System.out.println("- " + d);
        }
    }
        public void displayAllPatient(){
        System.out.println("doctors are: ");
        for(Patient p : patients){
            System.out.println("- " + p);
        }
    }
}