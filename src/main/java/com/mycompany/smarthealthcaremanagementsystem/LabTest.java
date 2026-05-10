
package com.mycompany.smarthealthcaremanagementsystem;
import java.util.Date;
public class LabTest {
    private int testId;
    private String testName;
    private String result;
    private Date date;
    private Doctor doc;
    private Patient patient;
    private static int counterIdLab=0;
    
    /*public LabTest(int testId, String testName, Date date) {
        this.testId = testId;
        this.testName = testName;
        this.date = date;
        this.result = "in progres";
    }*/

    public LabTest( String testName, Date date, Doctor doc, Patient patient) {
        counterIdLab++;
        this.testId = counterIdLab;
        this.testName = testName;
        this.date = date;
        this.doc = doc;
        this.patient = patient;
        this.result = "in progress";
    }
    

    public void setResult(String result) {
        this.result = result;
    }

    
    public String getDetails() {
        return "LabTest\n" + "testId=" + testId + 
                ", testName=" + testName + 
                ", result=" + result + 
                ", date=" + date ;
    }
    
}
