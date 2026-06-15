package model.animals;

import model.AnimalKind;
import model.Herbivore;

public class Mouse extends Herbivore {
    public Mouse(int x, int y) {
        super(AnimalKind.MOUSE, x, y);
    }

    @Override
    public void eat() {
        // реализация логики для И травоядных И хищников
    }
}
