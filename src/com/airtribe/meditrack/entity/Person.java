
package com.airtribe.meditrack.entity;

import java.io.Serializable;
import com.airtribe.meditrack.util.Validator;

public abstract class Person implements Serializable {

    // Static variable shared by all Person objects
    private static int totalPersons = 0;

    // Instance variables
    private final int id;
    private String name;
    private int age;
    private String email;
    private String phone;

    // Static initialization block
    static {
        System.out.println("Person class initialized.");
    }

    // Constructor
    public Person(int id, String name, int age,
                  String email, String phone) {

        this.id = id;

        setName(name);
        setAge(age);
        setEmail(email);
        setPhone(phone);

        totalPersons++;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    // Setters with centralized validation
    public void setName(String name) {
        Validator.validateName(name);
        this.name = name.trim();
    }

    public void setAge(int age) {
        Validator.validateAge(age);
        this.age = age;
    }

    public void setEmail(String email) {
        Validator.validateEmail(email);
        this.email = email.trim();
    }

    public void setPhone(String phone) {
        Validator.validatePhone(phone);
        this.phone = phone;
    }

    // Static method
    public static int getTotalPersons() {
        return totalPersons;
    }

    // Abstract method
    public abstract void displayDetails();

    // Common method
    public void introduce() {

        System.out.println(
                "Hello, my name is " + name +
                        " and I am " + age + " years old."
        );
    }
}
