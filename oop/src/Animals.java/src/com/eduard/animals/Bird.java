package com.eduard.animals;

public class Bird extends Animal {
    public Bird(String name, int age) throws InvalidAnimalDataException {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " поёт: Чирик!");
    }

    public void fly(int height) {
        if (height < 0) {
            throw new AnimalActionException("Высота полёта не может быть отрицательной: " + height);
        }
        System.out.println(name + " летит на высоте " + height + " метров.");
    }
}
