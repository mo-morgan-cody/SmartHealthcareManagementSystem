package com.mycompany.smarthealthcaremanagementsystem;
import java.util.ArrayList;
public class Patient extends Person{
    private ArrayList<String> medicalHistory;
    private ArrayList<Appointment> appoint;
    private String diagnoses;
    public Patient(String name, int age,String diagnoses) {
        super(name, age);
        this.medicalHistory = new ArrayList<>();
        this.appoint = new ArrayList<>();
        this.diagnoses = diagnoses;
    }
    public void bookAppointment(Appointment a){
        appoint.add(a);
    }
    public void viewAppointment(){
        for(Appointment a : appoint)
        {
            System.out.println(a.toString());
        }
    }
    public void addMedicalRecord(String m){
        medicalHistory.add(m);
    }

    public void setDiagnoses(String diagnoses) {
        this.diagnoses = diagnoses;
    }

    public String getDiagnoses() {
        return diagnoses;
    }
    
    @Override
    public void displayInfo() {
        System.out.println("patient name: "+getName()+"\n"+"age: "+getAge());
        System.out.println("appointments: ");
             for(Appointment a : appoint){
            System.out.println(a.toString());
    }
    
}
}