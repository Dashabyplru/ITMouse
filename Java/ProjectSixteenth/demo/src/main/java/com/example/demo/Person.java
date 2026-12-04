package com.example.demo;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Person {
    public double age;
    public String name;
    public double height;

    public void printInfo(String path,Person person) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(path));
        writer.write((person.getAge()) + " ");
        writer.write((person.getHeight()) + " ");
        writer.write((person.getName()) + " ");
        writer.write("\n");
        writer.flush();
        writer.close();

    }

    public Person(double age, String name, double height) {
        this.age = age;
        this.name = name;
        this.height = height;
    }
    public double getAge(){
        return age;
    }
    public double getHeight(){
        return height;
    }
    public String getName(){
        return name;
    }

    public void setAge(double age) {
        this.age = age;
    }

    public void setHeight(double height) {
        this.height = height;
    }
}