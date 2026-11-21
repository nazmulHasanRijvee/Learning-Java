package com.example.app.main;

public class Main {

    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.displaySpecies();
    }

}


class Dog {
    void displaySpecies () {
        Animal animal = new Animal();

        animal.species = "Canine"; // Accessible and can modify it

        System.out.println("Species: " + animal.species);
    }
}