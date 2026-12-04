package com.example.cars;

import java.util.Locale;
import java.util.ResourceBundle;

public enum Res {
    INSTANCE;
    private ResourceBundle resourceBundle;

    private final String resourceName = "text";

    private Res(){
        resourceBundle = ResourceBundle.getBundle(resourceName, Locale.getDefault());
    }

    public void changeResources(Locale locale){
        resourceBundle = ResourceBundle.getBundle(resourceName, locale);
    }

    public String getString(String key){
        return resourceBundle.getString(key);
    }




}
