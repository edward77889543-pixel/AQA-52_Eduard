package com.eduard.animals;

public class Main {
    public static void main(String[] args) {
        try {
            Animal dog = new Dog("Шарик", 3, 18.5);
            Animal cat = new Cat("Мурка", 2, 4.2);
            Bird bird = new Bird("Кеша", 1, 0.9);
            Animal fish = new Fish("Золотая рыбка", 1, 0.2);
            Animal horse = new Horse("Буян", 5, 380.0);

            dog.makeSound();
            cat.makeSound();
            bird.makeSound();
            fish.makeSound();
            horse.makeSound();

            dog.eat();
            cat.sleep();

        } catch (InvalidAnimalDataException e) {
            System.out.println("Ошибка при создании животного: " + e.getMessage());
        }
    }
}

