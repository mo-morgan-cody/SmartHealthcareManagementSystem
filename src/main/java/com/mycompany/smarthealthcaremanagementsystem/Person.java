
package com.mycompany.smarthealthcaremanagementsystem;
public abstract class Person {
    private int id;
    private String name;
    private int age;
    static int counterId = 0;
    public Person(String name,int age)
    {
        this.name=name;
        this.age=age;
        counterId++;
        this.id = counterId;    
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
    
    public abstract void displayInfo();

    @Override
    public String toString() {
        return "person{" + "id=" + id + ", name=" + name + ", age=" + age + '}';
    }
    
}