package com.eduard.animals;

public class Cat extends Animal {
    public Cat(String name, int age) throws InvalidAnimalDataException {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " говорит: Мяу!");
    }
}
