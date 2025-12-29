package com.eduard.animals;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Zoo {
    private final List<Animal> animals = new ArrayList<>();

    public void addAnimal(Animal animal) {
        if (animal != null) {
            animals.add(animal);
        }
    }

    public void removeAnimal(Animal animal) {
        animals.remove(animal);
    }

    public List<Animal> getAnimals() {
        return Collections.unmodifiableList(animals);
    }

    public Animal findHeaviest() {
        if (animals.isEmpty()) return null;
        return Collections.max(animals, Comparator.comparingDouble(Animal::getWeight));
    }

    public Animal findLightest() {
        if (animals.isEmpty()) return null;
        return Collections.min(animals, Comparator.comparingDouble(Animal::getWeight));
    }

    // Опционально: загрузка животных под грузоподъёмность (простая жадная стратегия)
    public List<Animal> loadTruck(double capacity) {
        List<Animal> result = new ArrayList<>();
        if (capacity <= 0 || animals.isEmpty()) return result;

        // Отсортируем от самых лёгких к тяжёлым, чтобы уместить как можно больше
        List<Animal> sorted = new ArrayList<>(animals);
        sorted.sort(Comparator.comparingDouble(Animal::getWeight));

        double total = 0.0;
        for (Animal a : sorted) {
            if (total + a.getWeight() <= capacity) {
                result.add(a);
                total += a.getWeight();
            }
        }
        return result;
    }
}

