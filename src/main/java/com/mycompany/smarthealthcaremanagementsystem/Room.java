package com.mycompany.smarthealthcaremanagementsystem;
import java.util.ArrayList;
public class Room {
    private int roomNumber;
    private String type;
    private boolean isAvelable;
    private Patient currentPatient;

    public Room(int roomNumber, String type) {
        this.roomNumber = roomNumber;
        this.type = type;
        isAvelable = true;
    }
    public void assignRoom(Patient p){
        if(isAvelable){
            currentPatient=p;
            System.out.println("room number: " + roomNumber + 
                    "is assigned to: " + p.getName());
            isAvelable = false;
        }
            else{
                    System.out.println("the room isn't avelable");
                    }
            
        
    }
    public void freeRoom(){
        if(isAvelable == false)
        {
           currentPatient = null;
           isAvelable = true;
        }
        else{
            System.out.println("room number: " + roomNumber + 
                    "is availbale to be assigned"); 
        }
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getType() {
        return type;
    }


    
}
