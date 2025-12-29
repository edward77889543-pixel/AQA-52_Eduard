package com.eduard.animals;

public class Cat extends Animal {
    public Cat(String name, int age, double weight) throws InvalidAnimalDataException {
        super(name, age, weight);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " говорит: Мяу!");
    }
}
