package model.animals;

import model.AnimalKind;
import model.Herbivore;

public class Caterpillar extends Herbivore {
    public Caterpillar(int x, int y) {
        super(AnimalKind.CATERPILLAR, x, y);
    }

    @Override
    public void eat() {
        // реализация логики для И травоядных И хищников
    }
}
