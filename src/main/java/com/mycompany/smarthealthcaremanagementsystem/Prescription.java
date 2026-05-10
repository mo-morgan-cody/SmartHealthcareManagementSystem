package com.mycompany.smarthealthcaremanagementsystem;
import java.util.ArrayList;
public class Prescription {
    private ArrayList<Medicine> medicines;
    private String dosage;

    public Prescription(ArrayList<Medicine> medicines, String dosage) {
        this.medicines = new ArrayList<>(medicines);//*/**/*/*/*/*/*
        //this.medicines = medicines;
        this.dosage = dosage;
    }

    public ArrayList<Medicine> getMedicines() {
        return medicines;
    }

    public String getDosage() {
        return dosage;
    }
    

    public void printPrescription() {
        for(Medicine med : medicines){
            System.out.println("the medecine is " + med);
        }
        System.out.println("the dosage is " + dosage);
        //System.out.println("the medicines in prescription is: \n" + medicines +"the dosage is \n" + dosage);
    }
}
