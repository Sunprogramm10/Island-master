package model.animals;

import model.*;

public class Eagle extends Predator {
    public Eagle (int x, int y) {
        super(AnimalKind.EAGLE, x, y);
    }

    @Override
    public void eat() {

    }

    @Override
    public void move(Animal animal, Island island) {

    }
}
