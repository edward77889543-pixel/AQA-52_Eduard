package com.eduard.animals;

public class Dog extends Animal {
    public Dog(String name, int age) throws InvalidAnimalDataException {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " говорит: Гав!");
    }
}


