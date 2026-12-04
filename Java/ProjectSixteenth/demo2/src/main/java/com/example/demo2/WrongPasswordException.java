package com.example.demo2;
public class WrongPasswordException extends Exception{

    public WrongPasswordException(String s){
        super(s);
    }
    @Override
    public String toString(){
        return "WrongPasswordException { message = "+ getMessage()+" }";
    }
}