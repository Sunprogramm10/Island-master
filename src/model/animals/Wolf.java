package model.animals;

import model.*;

import java.util.concurrent.ThreadLocalRandom;

import static model.AnimalKind.*;

/*
 HORSE(400, 20, 4, 60),
    DEER(300, 20, 4, 50),
    RABBIT(2, 150, 2, 0.45),
    MOUSE(0.05, 500, 1, 0.01),
    GOAT(60, 140, 3, 10),
    SHEEP(70, 140, 3, 15),
    PIG(400, 50, 2, 50),
    BUFFALO(700, 10, 3, 100),
    DUCK(1
 */
public class Wolf extends Predator {
    public Wolf(int x, int y) {
        super(AnimalKind.WOLF, x, y);
    }

    @Override
    public void eat() {

    }

    @Override
    public void move(Animal animal, Island island) {

    }
}
