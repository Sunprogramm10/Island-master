package model.animals;

import model.AnimalKind;
import model.Herbivore;

public class Duck extends Herbivore {
    public Duck(int x, int y) {
        super(AnimalKind.DUCK, x, y);
    }

    @Override
    public void eat() {
        // реализация логики для И травоядных И хищников
    }
}
