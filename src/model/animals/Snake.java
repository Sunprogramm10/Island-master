package model.animals;

import model.*;


public class Snake extends Predator {
    public Snake (int x, int y) {
        super(AnimalKind.SNAKE, x, y);
    }

    @Override
    public void eat() {

    }

    @Override
    public void move(Animal animal, Island island) {

    }
}
