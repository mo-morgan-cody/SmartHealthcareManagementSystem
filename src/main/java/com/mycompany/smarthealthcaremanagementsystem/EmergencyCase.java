
package com.mycompany.smarthealthcaremanagementsystem;
import java.util.Date;

public class EmergencyCase extends Appointment{
    String severity;
    String emergencyType;
    public EmergencyCase(String severity, String emergencyType, Patient patient, Doctor doctor, Date date) {
        super(patient, doctor, date);
        this.severity = severity;
        this.emergencyType = emergencyType;
    }
    
    public void escalate(){
        if(severity.equals("Acute") && emergencyType.equals("critical")){
            System.out.println("this case is in need for quick intervention from a doctor");
            System.out.println("this case Dr. " + getDoctor().getName() + "will deal with");
        }
        if(severity.equals("modirated") && emergencyType.equals("normal")){
            System.out.println("no critical case");
        }
    }
    @Override
    public String toString() {
        return "EmergencyCase{" + "severity=" + severity + ", emergencyType=" + emergencyType + '}';
    }
    
    
}