package service;

import model.*;
import model.animals.TickCounters;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public class EatService {


    public void eat(Cell cell) {


        // 1. Проверка животного на сытость (foodKg)


        // 1. Определяем,кто пытается поесть
        // 2. Если травояденое - одно поведение (смотрим, есть ли трава на клетке)
        // 3. Получаем животных всех, если среди них есть еда для хищника - идем в eatTable
        // 4. На это животное мы кидаем рандом - то мы его съедаем
        // 5. Если мы его съедаем --foodKg, если едим ++foodKg

// 1.
        // заполняем маппу в маппе в EatTable
        EatTable eatTable = new EatTable();
        eatTable.procent();
        List<Animal> animalsInCell = cell.getAnimals();
        List<Animal> deadAnimals = new ArrayList<>();
        for (Animal animalThis : animalsInCell) {
            if (!animalThis.isDead()) {
                animalThis.hungerTick();
                // 2.
                if (animalThis.inTheStomach <= (animalThis.getFoodKg() / 100) * 16) {
                    if (animalThis instanceof Herbivore && cell.getGrass() >= animalThis.getAnimalKind().foodForFull) {
                        cell.setGrass(cell.getGrass() - (animalThis.getAnimalKind().foodForFull - animalThis.inTheStomach));
                        animalThis.inTheStomach = animalThis.getAnimalKind().foodForFull;
                    }
                }
                //   Если хищник - смотрим, есть запасы с прошлой охоты, то съест
                // если нет, то пойдет охотиться

                if (animalThis instanceof Predator) {
                    if (animalThis.supply + animalThis.inTheStomach >= animalThis.getFoodKg()) {
                        animalThis.supply = -(animalThis.getFoodKg() - animalThis.inTheStomach);
                        animalThis.inTheStomach = animalThis.getFoodKg();
                    }
                    if (animalThis.supply + animalThis.inTheStomach < animalThis.getFoodKg()) {
                        // 3.
                        Map<AnimalKind, Integer> predat = eatTable.predators.get(animalThis.getAnimalKind());
                        for (Animal animal : animalsInCell) {
                            // Выполняем действия, если животное найдено
                            if (predat.containsKey(animal.getAnimalKind())) {
                                int procents = predat.get(animal.getAnimalKind());
                                // 4. На это животное мы кидаем рандом
                                int randomNumber = ThreadLocalRandom.current().nextInt(0, 100);
                                if (randomNumber < procents) {
                                    // Если вес добычи больше чем нужно животному для полного насыщения, то откладываем запас
                                    if (animal.getAnimalKind().weight > animalThis.getFoodKg() - animalThis.inTheStomach) {
                                        animalThis.supply = animal.getAnimalKind().weight - (animalThis.getFoodKg() - animalThis.inTheStomach);
                                        animalThis.inTheStomach = animalThis.getFoodKg();
                                        break;
                                    } else {
                                        animalThis.inTheStomach = animalThis.getFoodKg() - (animalThis.getFoodKg() - animalThis.inTheStomach - animal.getAnimalKind().weight);

                                    }
                                    deadAnimals.add(animal);
                                    TickCounters.eatenAnimals++;
                                }
                            }
                        }
                    }
                }
            }

        }
        cell.getAnimals().removeAll(deadAnimals);


    }
}
