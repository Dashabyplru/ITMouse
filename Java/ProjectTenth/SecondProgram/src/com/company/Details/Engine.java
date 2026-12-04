package com.company.Details;

public class Engine {
    int power;
    String manufactures;
    public void setPower(int power){
        this.power = power;
    }
    public void setManufactures(String manufactures){
        this.manufactures = manufactures;
    }
    public int getPower(){
        return power;
    }
    public String getManufactures(){
        return manufactures;
    }
    public Engine(int power,String manufactures){
        this.power= power;
        this.manufactures = manufactures;
    }
}
