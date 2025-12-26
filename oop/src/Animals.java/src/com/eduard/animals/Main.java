package com.eduard.animals;

public class Main {
    public static void main(String[] args) {
        try {
            Animal dog = new Dog("Шарик", 3);
            Animal cat = new Cat("Мурка", 2);
            Bird bird = new Bird("Кеша", 1);
            Animal fish = new Fish("Золотая рыбка", 1);
            Animal horse = new Horse("Буян", 5);

            dog.makeSound();
            cat.makeSound();
            bird.makeSound();
            fish.makeSound();
            horse.makeSound();

            dog.eat();
            cat.sleep();

            try {
                bird.fly(-5);
            } catch (AnimalActionException e) {
                System.out.println("Ошибка действия животного: " + e.getMessage());
            }

        } catch (InvalidAnimalDataException e) {
            System.out.println("Ошибка при создании животного: " + e.getMessage());
        }
    }
}



