import model.AnimalKind;
import model.Island;
import model.animals.AnimalsFactory;
import model.animals.TickCounters;
import service.LifeCycle;
import service.SimulationEngine;
import service.WorldFactory;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        // размер острова
        Island island = new Island(10, 20);
        // allAnimals сколько создать животных всего вначале
        WorldFactory worldFactory = new WorldFactory(island, 8000);
        worldFactory.makeAnimals();
        System.out.println(worldFactory.howManyAnimal);
        LifeCycle lifeCycle = new LifeCycle(island, 15, 5);
        SimulationEngine simulationEngine = new SimulationEngine(lifeCycle);
        simulationEngine.start();
        System.out.println(TickCounters.bornAnimals);
        System.out.println(TickCounters.eatenAnimals);
        System.out.println(TickCounters.deadAnimals);
    }
}