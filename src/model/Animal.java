package model;

import model.AnimalKind;

import java.util.concurrent.TimeUnit;

public abstract class Animal {

    private final AnimalKind animalKind;

    private int x;
    private int y;

    // текущее насыщение
    private double foodKg;
    public double inTheStomach;
    public double supply;
    public AnimalKind getAnimalKind() {
        return animalKind;
    }

    protected Animal(AnimalKind animalKind, int x, int y) {
        this.animalKind = animalKind;
        this.x = x;
        this.y = y;
        this.foodKg = animalKind.foodForFull;
        inTheStomach = animalKind.foodForFull;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public double getFoodKg() {
        return foodKg;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public abstract void reproduce();

    public abstract void eat();

    public abstract void move(Animal animal, Island island);

    // можете сделать свою реализацию
    public synchronized void hungerTick() {

        //   за 1 час в симуляции животное потеряет 2% еды в желудке
        inTheStomach =- (this.getFoodKg()/100) * 20;


        }


    public boolean isDead() {
        return inTheStomach <= 0;
    }

}
