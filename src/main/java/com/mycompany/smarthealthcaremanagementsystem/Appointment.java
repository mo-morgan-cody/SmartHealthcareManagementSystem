
package com.mycompany.smarthealthcaremanagementsystem;

import java.util.Date;
public class Appointment {
    private Patient patient;
    private Doctor doctor;
    private Date date;
    private String status;

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public Date getDate() {
        return date;
    }
    public Appointment(Patient patient, Doctor doctor, Date date) {
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
        this.status = "wating";
    }
    public void cancleAppointment(){
        if(this.status.equals("cancelled"))
        {
            System.out.println("appointment cancelled");
        }
        else{
            this.status="cancelled";//to make sure it was cancelled
            System.out.println("appointment cancelled successfully");
        }
    }
    public void completeAppointement()
    {
        if(this.status.equals("completed"))
        {
            System.out.println("the appointment completed");
        }
        else{
        this.status = "completed";
            System.out.println("the appointment completed successfully");
        }
    }
    
    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "appointment{" + "patient =" + patient + ", doctor=" + doctor + ", date=" + date + ", status=" + status + '}';
    }
    
}