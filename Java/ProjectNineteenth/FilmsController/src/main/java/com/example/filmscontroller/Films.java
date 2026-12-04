package com.example.filmscontroller;

import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;

import java.util.List;

public class Films {
    public String name;
    public List<String> genre;

    public Films(String name, List<String> genre) {
        this.genre = genre;
        this.name = name;
    }

    /*public void setGenre() {
        this.genre = Context.getInstance().getFilmsController().checkBoxes;
    } */

    /* public void setName(String name) {
        this.name = String.valueOf(Context.getInstance().getFilmsController().getTxName());
    } */

    public String getName() {
        return name;
    }

    /*public CheckBox[] getGenre() {
        return genre;
    }*/


}
