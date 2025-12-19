package com.diego;

public class Bird extends Animal {

    @Override
    public void makeSound() {
        System.out.println("Sonido de ave");
    }

    public void fly() {
        System.out.println("El ave está volando");
    }
}
