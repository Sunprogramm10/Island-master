package model.animals;

import model.*;

public class Bear extends Predator {
    public Bear (int x, int y) {
        super(AnimalKind.BEAR, x, y);
    }

    @Override
    public void eat() {

    }

    @Override
    public void move(Animal animal, Island island) {

    }
}
