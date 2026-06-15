package service;

import model.Animal;
import model.AnimalKind;
import model.Cell;
import model.Island;
import model.animals.TickCounters;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LifeCycle {
    public final Island island;
    public ReproduceService reproduceService;
    EatService eatService = new EatService();
    MoveService moveService = new MoveService();
    private final ExecutorService executorService;


    // продумать выращивание травы с каждым тактом
    private final int grass;

    public LifeCycle(Island island, int fixedThreadPool, int grass) {
        this.island = island;
        this.executorService = Executors.newFixedThreadPool(fixedThreadPool, r -> {
            Thread thread = new Thread(r, "island-thread");
            return thread;
        });
        this.grass = grass;
    }

    public void runTuck() throws InterruptedException {
        runReproduce();
        runEat();
        runGrass();
        runMove();
        phaseStarve();
    }

    private void runReproduce() throws InterruptedException {
        List<Callable<Void>> tasks = new ArrayList<>();
        for (int i = 0; i < island.getWidth(); i++) {
            for (int j = 0; j < island.getHeight(); j++) {
                int finalJ = j;
                int finalI = i;
                // создаем задачи
                Callable<Void> singleTask = () -> {
                    Cell currentCell = island.getCell(finalI, finalJ);
                    // вычисляем какие животные обитают на данной клетке
                    List<Animal> kindOfAnimal = new ArrayList<>(currentCell.getAnimals());
                    //  создаем карту, чтобы оставить только одно животное каждого вида
                    Map<AnimalKind, Animal> uniqueKinds = new HashMap<>();

                    for (Animal animal : kindOfAnimal) {
                        // put положит вид первый раз, а при повторе просто обновит
                        uniqueKinds.put(animal.getAnimalKind(), animal);
                    }

                    //  Теперь отправляем в метод reproduce по одному представителю вида
                    for (Animal uniqueAnimal : uniqueKinds.values()) {
                        reproduceService = new ReproduceService();
                        reproduceService.reproduce(uniqueAnimal, currentCell);
                    }
                    return null;
                };
                tasks.add(singleTask);
            }
        }
        executorService.invokeAll(tasks);
    }

    private void runEat() throws InterruptedException {
        List<Callable<Void>> tasks = new ArrayList<>();
        for (int i = 0; i < island.getWidth(); i++) {
            for (int j = 0; j < island.getHeight(); j++) {
                int finalJ = j;
                int finalI = i;
                // создаем задачи
                Callable<Void> singleTask = () -> {
                    Cell currentCellEat = island.getCell(finalI, finalJ);
                    eatService.eat(currentCellEat);

                    return null;
                };
                tasks.add(singleTask);
            }
        }
        executorService.invokeAll(tasks);
    }

    private void runGrass() throws InterruptedException {
        List<Callable<Void>> tasks = new ArrayList<>();
        for (int i = 0; i < island.getWidth(); i++) {
            for (int j = 0; j < island.getHeight(); j++) {
                int finalJ = j;
                int finalI = i;
                // создаем задачи
                Callable<Void> singleTask = () -> {
                    Cell currentCellGrass = island.getCell(finalI, finalJ);
                    currentCellGrass.setGrass(currentCellGrass.getGrass() + 0.1);

                    return null;
                };
                tasks.add(singleTask);
            }
        }
        executorService.invokeAll(tasks);

    }

    private void runMove() throws InterruptedException {
        List<Callable<Void>> tasks = new ArrayList<>();
        for (int i = 0; i < island.getWidth(); i++) {
            for (int j = 0; j < island.getHeight(); j++) {
                int finalJ = j;
                int finalI = i;
                // создаем задачи
                Callable<Void> singleTask = () -> {
                    Cell currentCellMove = island.getCell(finalI, finalJ);
                    List<Animal> kindOfAnimalMove = currentCellMove.getAnimals();
                    for (Animal animal : kindOfAnimalMove) {
                        moveService.move(animal, island, finalJ, finalI);
                    }


                    return null;
                };
                tasks.add(singleTask);
            }
        }
        executorService.invokeAll(tasks);

    }

    private void phaseStarve() throws InterruptedException {
        List<Callable<Void>> tasks = new ArrayList<>();
        for (int i = 0; i < island.getWidth(); i++) {
            for (int j = 0; j < island.getHeight(); j++) {
                int finalJ = j;
                int finalI = i;
                // создаем задачи
                Callable<Void> singleTask = () -> {
                    Cell currentCellHungry = island.getCell(finalI, finalJ);
                    List<Animal> kindOfAnimalHungry = currentCellHungry.getAnimals();
                    for (Animal animal : kindOfAnimalHungry) {
                        if (animal.isDead()) {
                            currentCellHungry.getAnimals().remove(animal);
                            TickCounters.deadAnimals++;
                        }
                    }


                    return null;
                };
                tasks.add(singleTask);
            }
        }
        executorService.invokeAll(tasks);
    }

    private void shutdown() {
        executorService.shutdown();
    }

}
