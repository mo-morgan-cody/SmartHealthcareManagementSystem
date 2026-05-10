
package com.mycompany.smarthealthcaremanagementsystem;
public class Nurse extends Person{
    private  String department;
    private String shift;
    

    public Nurse(String department, String shift,String name, int age) {
        super(name, age);
        this.department = department;
        this.shift = shift;
    }
    public void assistdoctor(Doctor d)
    {
        System.out.println("Nurse: " + getName() + "is assistant for Dr. " + d.getName());
    }
    public void updatePatientRecord(Patient p,String record){
        p.addMedicalRecord(record);
        System.out.println("record added for patient: " + p.getName());
    }
    @Override
    public void displayInfo() {
        System.out.println("Name: " + getName());
        System.out.println("Id: " + getId());
        System.out.println("Age: " + getAge());
        System.out.println("Shift: " + shift);
        System.out.println("Department: " + department);
    }
    
}