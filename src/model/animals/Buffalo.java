package model.animals;

import model.AnimalKind;
import model.Herbivore;

public class Buffalo extends Herbivore {
    public Buffalo(int x, int y) {
        super(AnimalKind.BUFFALO, x, y);
    }

    @Override
    public void eat() {
        // реализация логики для И травоядных И хищников
    }
}
