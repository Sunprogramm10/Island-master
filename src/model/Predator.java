package model;

import service.MoveService;

import java.util.List;

import java.util.concurrent.ThreadLocalRandom;

public abstract class Predator extends Animal {
    List<Animal> animalsInCell;
    MoveService moveService = new MoveService();

    public Predator(AnimalKind animalKind, int x, int y) {
        super(animalKind, x, y);
    }


    @Override
    public void reproduce() {
    }

    @Override
    public void eat() {

    }

    @Override
    public void move(Animal animal, Island island) {

    }
}
