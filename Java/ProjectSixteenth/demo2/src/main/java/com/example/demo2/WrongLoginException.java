package com.example.demo2;

public class WrongLoginException extends Exception{

    public WrongLoginException(String s){
        super(s);
    }
    @Override
    public String toString(){
        return "WrongLoginException{ message = "+ getMessage()+" }";
    }

}
