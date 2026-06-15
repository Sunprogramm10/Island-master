package model.animals;

import model.AnimalKind;
import model.Herbivore;

public class Horse extends Herbivore {
    public Horse(int x, int y) {
        super(AnimalKind.HORSE, x, y);
    }

    @Override
    public void eat() {
        // реализация логики для И травоядных И хищников
    }
}
