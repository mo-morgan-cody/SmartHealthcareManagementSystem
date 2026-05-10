/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.smarthealthcaremanagementsystem;
import java.util.ArrayList;
public class Department extends Manging{
    private int deptId;
    private String deptName;
    /*private ArrayList<Doctor> doctors;
    
    public Department(int deptId, String deptName) {
        this.deptId = deptId;
        this.deptName = deptName;
        this.doctors = new ArrayList<>(doctors);
    }*/

    public Department(int deptId, String deptName, ArrayList<Doctor> doctors, ArrayList<Patient> patients) {
        super(doctors, patients);
        this.deptId = deptId;
        this.deptName = deptName;
    }


    @Override
    public void addDoctor(Doctor d) {
        doctors.add(d);
    }

    @Override
    public void addPatient(Patient p) {
        patients.add(p);
    }
    
    public void displayDepartment(){
        System.out.println("department id is: " + deptId);
        System.out.println("department name is: " + deptName);
        System.out.println("doctors are: ");
        for(Doctor doc : doctors){
            System.out.println("-" + doc);
        }
        for(Patient p : patients){
            System.out.println("-" + p);
        }
    }
}