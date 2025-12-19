package com.diego;

public class SavingsAccount extends Account {

    public void addInterest() {
        balance += balance * 0.05;
    }
}
