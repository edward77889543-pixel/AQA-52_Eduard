package com.eduard.animals;

import java.util.List;

public class Solution {
    public static void main(String[] args) {
        try {
            Zoo zoo = new Zoo();

            Animal dog = new Dog("Шарик", 3, 18.5);
            Animal cat = new Cat("Мурка", 2, 4.2);
            Bird bird = new Bird("Кеша", 1, 0.9);
            Animal fish = new Fish("Золотая рыбка", 1, 0.2);
            Animal horse = new Horse("Буян", 5, 380.0);

            zoo.addAnimal(dog);
            zoo.addAnimal(cat);
            zoo.addAnimal(bird);
            zoo.addAnimal(fish);
            zoo.addAnimal(horse);

            Animal heaviest = zoo.findHeaviest();
            Animal lightest = zoo.findLightest();

            if (heaviest != null) {
                System.out.println("Самое тяжёлое: " + heaviest.getName() + " (" + heaviest.getWeight() + " кг)");
            }
            if (lightest != null) {
                System.out.println("Самое лёгкое: " + lightest.getName() + " (" + lightest.getWeight() + " кг)");
            }

            // Опционально: загрузка животных под грузоподъёмность машины
            double capacity = 25.0; // грузоподъёмность в кг (пример)
            List<Animal> loaded = zoo.loadTruck(capacity);
            double sum = loaded.stream().mapToDouble(Animal::getWeight).sum();
            System.out.println("Загружено животных: " + loaded.size() + ", общий вес: " + sum + " кг");
            for (Animal a : loaded) {
                System.out.println("- " + a.getName() + " (" + a.getWeight() + " кг)");
            }

        } catch (InvalidAnimalDataException e) {
            System.out.println("Ошибка при создании животного: " + e.getMessage());
        } catch (AnimalActionException e) {
            System.out.println("Ошибка действия животного: " + e.getMessage());
        }
    }
}
