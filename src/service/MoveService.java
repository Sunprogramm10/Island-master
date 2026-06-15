package service;

import model.Animal;
import model.Island;
import model.animals.Direction;

import java.util.concurrent.ThreadLocalRandom;

public class MoveService {
    int maxSteps;
    public int steps;

    public void move(Animal animal, Island island, int x, int y) {
        // 1. Количество шагов для животных
        maxSteps = animal.getAnimalKind().speedAnimal;

        // 2. Рандом (но в рамках максимальных шагов для животного)

        steps = ThreadLocalRandom.current().nextInt(0, steps);
        // 3. Выбираем направление (нужно сделать класс DIRECTION)
        Direction direction = new Direction(animal, x, y);
        // 4. relocate из Island
        island.relocate(direction, animal, x, y);
    }
}
