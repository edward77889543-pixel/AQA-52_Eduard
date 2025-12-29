package com.eduard.animals;

public class Dog extends Animal {
    public Dog(String name, int age, double weight) throws InvalidAnimalDataException {
        super(name, age, weight);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " говорит: Гав!");
    }
}
