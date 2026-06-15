package model.animals;

import model.Animal;
import model.Cell;
import service.MoveService;

import java.util.concurrent.ThreadLocalRandom;

public class Direction {
    int x;
    int y;
    Animal animal;
    public Cell moveTo;
    MoveService moveService = new MoveService();

    public Direction(Animal animal, int x, int y) {
        this.x = x;
        this.y = y;
        this.animal = animal;
    }

    public Cell move() {
        int randomNumber = ThreadLocalRandom.current().nextInt(1, 5);
        switch (randomNumber) {
            case 1:
                if (y - moveService.steps >= 0) {
                    y = -moveService.steps;
                    moveTo = new Cell(x, y);
                } else {
                    moveTo = new Cell(x, y);
                }
                break;
            case 2:
                if (x + moveService.steps >= 0) {
                    x = moveService.steps;
                    moveTo = new Cell(x, y);
                } else {
                    moveTo = new Cell(x, y);
                }
                break;

            case 3:
                if (moveService.steps >= 0) {
                    y = +moveService.steps;
                    moveTo = new Cell(x, y);
                } else {
                    moveTo = new Cell(x, y);
                }
                break;

            case 4:
                if (x - moveService.steps >= 0) {
                    x = -moveService.steps;
                    moveTo = new Cell(x, y);
                } else {
                    moveTo = new Cell(x, y);
                }
                               break;

        }
        return moveTo;
    }
}
