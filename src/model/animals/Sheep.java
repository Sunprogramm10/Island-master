package model.animals;

import model.AnimalKind;
import model.Herbivore;

public class Sheep extends Herbivore {
    public Sheep(int x, int y) {
        super(AnimalKind.SHEEP, x, y);
    }

    @Override
    public void eat() {
        // реализация логики для И травоядных И хищников
    }
}
