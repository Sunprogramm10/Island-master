package model.animals;

import model.AnimalKind;
import model.Herbivore;

public class Pig extends Herbivore {
    public Pig(int x, int y) {
        super(AnimalKind.PIG, x, y);
    }

    @Override
    public void eat() {
        // реализация логики для И травоядных И хищников
    }
}
