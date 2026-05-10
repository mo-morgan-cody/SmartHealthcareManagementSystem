
package com.mycompany.smarthealthcaremanagementsystem;
public class Insurance {
    private String providar;
    private String policyNumber;
    private double coverage;

    public Insurance(String providar, String policyNumber, double coverage) {
        this.providar = providar;
        this.policyNumber = policyNumber;
        this.coverage = coverage;
    }
    public boolean VerifyCoverage(){
        
        if(coverage < 1000){
            System.out.println("the verification of insurance is: *Failed* (low coverage)");
            return false;
        }
        else{
            System.out.println("the verification of insurance is: *Passed*");
            return true;
        }
    }

    
    public String getInsurance() {
        return "Insurance:\n" + "providar=" + providar + ", policyNumber=" + policyNumber + ", coverage=" + coverage + '}';
    }
    
}