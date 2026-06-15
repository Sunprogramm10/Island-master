package service;

import model.Animal;
import model.Cell;
import model.Island;
import model.animals.*;

import java.util.Random;

import static model.AnimalKind.*;

public class WorldFactory {
    Island island;
    Random random = new Random();
    AnimalsFactory animalsFactory = new AnimalsFactory();
    Animal animal;
    Cell cellSpawn;
    int allAnimals;
    int herbovores;
    int predators;
    int whatAnimal;
    public int howManyAnimal;
    int onX;
    int onY;

    private final Cell[][] cells;

    public WorldFactory(Island island, int allAnimals) {
        this.allAnimals = allAnimals;
        this.island = island;
        cells = island.cells;
    }

    public void makeAnimals() {
        predators = Math.round((int) allAnimals / 3 * 2);
        herbovores = allAnimals - predators;
        for (int i = 0; i < allAnimals; i++) {
            whatAnimal = random.nextInt(15);
            onX = random.nextInt(cells.length);
            onY = random.nextInt(cells[0].length);
            switch (whatAnimal) {
                case 0:
                    animal = new Wolf(onX, onY);
                    break;
                case 1:
                    animal = new Snake(onX, onY);
                    break;
                case 2:
                    animal = new Fox(onX, onY);
                    break;
                case 3:
                    animal = new Bear(onX, onY);
                    break;
                case 4:
                    animal = new Eagle(onX, onY);
                    break;
                case 5:
                    animal = new Horse(onX, onY);
                    break;
                case 6:
                    animal = new Deer(onX, onY);
                    break;
                case 7:
                    animal = new Rabbit(onX, onY);
                    break;
                case 8:
                    animal = new Mouse(onX, onY);
                    break;
                case 9:
                    animal = new Goat(onX, onY);
                    break;
                case 10:
                    animal = new Sheep(onX, onY);
                    break;
                case 11:
                    animal = new Pig(onX, onY);
                    break;
                case 12:
                    animal = new Buffalo(onX, onY);
                    break;
                case 13:
                    animal = new Duck(onX, onY);
                    break;
                case 14:
                    animal = new Caterpillar(onX, onY);
                    break;
            }
            AnimalsFactory.create(animal.getAnimalKind(), onX, onY);
            cellSpawn = island.getCell(onX, onY);
            if (cellSpawn.tryAdd(animal, onX, onY)) {
                howManyAnimal++;
            }
            if (i > howManyAnimal) {
                i = howManyAnimal;
            }
        }
    }
}
