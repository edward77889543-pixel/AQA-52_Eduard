package com.eduard.animals;

public abstract class Animal {
    protected String name;
    protected int age;

    public Animal(String name, int age) throws InvalidAnimalDataException {
        if (name == null || name.isBlank()) {
            throw new InvalidAnimalDataException("Имя животного не может быть пустым");
        }

        if (age < 0) {
            throw new InvalidAnimalDataException("Возраст животного не может быть отрицательным");
        }

        this.name = name;
        this.age = age;
    }

    public abstract void makeSound();

    public void eat() {
        System.out.println(name + " ест пищу.");
    }

    public void sleep() {
        System.out.println(name + " спит.");
    }
}

