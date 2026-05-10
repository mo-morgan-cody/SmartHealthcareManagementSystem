
package com.mycompany.smarthealthcaremanagementsystem;
import java.util.Date;
public class MedicalRecord {
    private int recordId;
    private String description;
    private Date date;

    public MedicalRecord(int recordId, String description, Date date) {
        this.recordId = recordId;
        this.description = description;
        this.date = date;
    }
    public String getDetails(){
        return "Record Id is: " + recordId + 
                "description: " + description + 
                "the date when the record added is: " + date;
    }
}