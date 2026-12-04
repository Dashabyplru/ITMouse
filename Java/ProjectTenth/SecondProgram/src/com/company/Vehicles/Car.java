package com.company.Vehicles;

import com.company.Details.Engine;
import com.company.Professions.Driver;

public class Car {
    private String mark;
    private String carClass;
    private Engine engine;
    private Driver driver;
    public void start(){
        System.out.println("Поехали");
    }
    void stop(){
        System.out.println("Останавливаемся");
    }
    void turnLeft(){ System.out.println("Поворот налево"); }

    void turnRight(){
        System.out.println("Поворот направо");
    }
    public void printInfo(){
        System.out.println("Марка "+getMark()+", класс машины "+getCarClass()+", данные водителя "
                +getDriver()+",данные двигателя "+getEngine());
    }
    public void setMark(String f){
        mark = f;
    }
    public void setCarClass(String r){
        carClass = r;
    }
    public void setEngine(Engine h){
        engine = h;
    }
    public void setDriver(Driver s){
        driver = s;
    }
    String getMark(){
        return mark;
    }
    String getCarClass(){
        return carClass;
    }
    int getDriver(){
        return driver.getDrivingExperience();
    }
    String getEngine(){
        return engine.getManufactures() + " " + engine.getPower();
    }
}
