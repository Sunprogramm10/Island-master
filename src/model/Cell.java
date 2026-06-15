package model;

import java.util.ArrayList;
import java.util.List;

public class Cell {
    int x;
    int y;
    double grass = 5;
    public  List<Animal> animals = new ArrayList<>();

    public Cell(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public double getGrass() {
        return grass;
    }

    public void setGrass(double grass) {
        this.grass = grass;
    }

    // продумать для многопоточки, что лучше возвращать
    public List<Animal> getAnimals() {
        return animals;
    }

    public boolean tryAdd(Animal animal, int x, int y) {
        if (isFullForKind(animal)) {
            return false;
        }

        animals.add(animal);
        animal.setPosition(x, y);
        return true;
    }

    public boolean isFullForKind(Animal animal) {
        int howMany = 0;

        for (Animal animalForIt : animals) {
            if (animalForIt.getAnimalKind() == animal.getAnimalKind()) {
                howMany++;
            }
        }

        return howMany > animal.getAnimalKind().maxAnimals;
    }
}
