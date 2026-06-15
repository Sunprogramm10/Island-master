package service;

import model.Animal;
import model.AnimalKind;
import model.Cell;
import model.animals.AnimalsFactory;
import model.animals.TickCounters;

import java.util.List;

public class ReproduceService {

    public void reproduce(Animal animal, Cell cell) {
        // 1. Посмотреть сколько животных в клетке
        // 2. И если их больше 2-х - можем разможниться
        // можно кинуть рандом > 50 - размонажаемся
        // 3. AnimalsFactory.create

        //1.
        List<Animal> animalsInCell = cell.getAnimals();

//2.
        int howMany = 0;
        for (Animal animalThis : animalsInCell) {
            if (animalThis.getAnimalKind().equals(animal.getAnimalKind())) {
                howMany++;
            }
        }
        if (howMany >= 2 && cell.tryAdd(animal, cell.getX(), cell.getY())) {
            //3.
            Animal baby = AnimalsFactory.create(animal.getAnimalKind(), cell.getX(), cell.getY());
            cell.getAnimals().add(baby);
            TickCounters.bornAnimals++;
        }
    }
}
