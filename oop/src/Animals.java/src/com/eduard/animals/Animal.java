package com.eduard.animals;

public class Animal {
    protected String name;
    protected int age;
    protected double weight;

    public Animal(String name, int age, double weight) throws InvalidAnimalDataException {
        if (name == null || name.isBlank()) {
            throw new InvalidAnimalDataException("Имя животного не может быть пустым");
        }
        if (age < 0) {
            throw new InvalidAnimalDataException("Возраст животного не может быть отрицательным");
        }
        if (weight <= 0) {
            throw new InvalidAnimalDataException("Вес животного должен быть положительным");
        }
        this.name = name;
        this.age = age;
        this.weight = weight;
    }

    public void makeSound() { /* по умолчанию */ }

    public void eat() {
        System.out.println(name + " ест.");
    }

    public void sleep() {
        System.out.println(name + " спит.");
    }

    public double getWeight() {
        return weight;
    }

    public String getName() {
        return name;
    }
}

