package com.eduard.animals;

public class Horse extends Animal {
    public Horse(String name, int age, double weight) throws InvalidAnimalDataException {
        super(name, age, weight);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " ржёт: И-го-го!");
    }
}

