package com.diego;

public class Car extends Vehicle {

    public void honk() {
        System.out.println("Pii pii 😐");
    }

    @Override
    public void move() {
        System.out.println("El carro se está moviendo");
    }
}