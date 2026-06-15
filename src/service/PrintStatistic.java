package service;

import model.animals.TickCounters;

public class PrintStatistic {
    public static void print () {

        System.out.println("Количество съеденных" + TickCounters.eatenAnimals);
        System.out.println("Количество рожденных" + TickCounters.bornAnimals);
        System.out.println("Количество умерших" + TickCounters.deadAnimals);
    }
}
