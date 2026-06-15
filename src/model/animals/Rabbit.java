package model.animals;

import model.AnimalKind;
import model.Herbivore;

public class Rabbit extends Herbivore {
    public Rabbit(int x, int y) {
        super(AnimalKind.RABBIT, x, y);
    }
}
