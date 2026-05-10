
package com.mycompany.smarthealthcaremanagementsystem;
public class Bill {
    private int bill_Id;
    private double amount;
    private String PaymentStatus = "not paid";
    private static int idcounter = 0;
    public Bill( double amount) {
        this.bill_Id = idcounter++;
        this.amount = amount;
    }
    public void payBill(double amt){
            if(amt > amount)
            {
                System.out.println("recheck the bill");
                return;
            }
            this.amount -= amt;
            if(amount == 0)
            {
                PaymentStatus = "Paid";
            }
            else
            {    
                PaymentStatus = "Pending cause it partially paid";
            }
        System.out.println("payment succesfully operated");
        System.out.println("remaining amount is: " + this.amount);
        //System.out.println("the amount in hospital's account: " + amount);
    }
    public void checkBill(){
        if(PaymentStatus.equals("needs to be checked")){
            System.out.println("check the bill");
        }
    }

    public int getBill_Id() {
        return bill_Id;
    }
    
    public String getBillDetails(){
        return "the bill id is: " + bill_Id + 
                "amount paid is: " + amount + 
                "payment status is: " + PaymentStatus;
    }
    
}
