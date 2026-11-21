package com.example.app.user;

import com.example.app.main.Animal;

public class UserInfo extends Animal {

    void getSpecies() {
        species = "Homo Sapiens";
        System.out.println("Species is: " + species);
    }

    public static void main(String[] args) {
        new UserInfo().getSpecies();
    }

}
