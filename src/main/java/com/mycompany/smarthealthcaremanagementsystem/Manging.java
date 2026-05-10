
package com.mycompany.smarthealthcaremanagementsystem;
import java.util.ArrayList;
public abstract class Manging {
    protected ArrayList<Doctor> doctors;
    protected ArrayList<Patient> patients;
    public Manging(ArrayList<Doctor> doctors,ArrayList<Patient> patients) {
        this.doctors = new ArrayList<>(doctors);
        this.patients = new ArrayList<>(patients);
    }

    public ArrayList<Doctor> getDoctors() {
        return doctors;
    }
    
    public abstract void addDoctor(Doctor d);
    public abstract void addPatient(Patient p);
}