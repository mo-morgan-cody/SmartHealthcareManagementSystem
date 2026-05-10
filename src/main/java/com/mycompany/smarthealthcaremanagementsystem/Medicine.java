package com.mycompany.smarthealthcaremanagementsystem;
public class Medicine {
    private String name;
    private String type;
    private String sideEffects;

    public Medicine(String name, String type, String sideEffects) {
        this.name = name;
        this.type = type;
        this.sideEffects = sideEffects;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getSideEffects() {
        return sideEffects;
    }
    public String getInfo(){
        return "medicine: " + name + 
                "type of medicine: " + type + 
                "\n side effects of medicine: " + sideEffects;
    }
}