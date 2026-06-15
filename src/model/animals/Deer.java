package model.animals;

import model.AnimalKind;
import model.Herbivore;

public class Deer extends Herbivore {
    public Deer(int x, int y) {
        super(AnimalKind.DEER, x, y);
    }

    @Override
    public void eat() {
        // реализация логики для И травоядных И хищников
    }
}
