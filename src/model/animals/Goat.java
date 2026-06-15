package model.animals;

import model.AnimalKind;
import model.Herbivore;

public class Goat extends Herbivore {
    public Goat(int x, int y) {
        super(AnimalKind.GOAT, x, y);
    }

    @Override
    public void eat() {
        // реализация логики для И травоядных И хищников
    }
}
