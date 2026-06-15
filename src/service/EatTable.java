package service;

import model.Animal;
import model.AnimalKind;
import model.animals.Duck;
import model.animals.Snake;
import model.animals.Wolf;

import java.util.HashMap;
import java.util.Map;

public class EatTable {
    Map<AnimalKind, Map<AnimalKind, Integer>> predators = new HashMap<>();


    public void procent() {
        Map<AnimalKind, Integer> wolf = new HashMap<>();
        wolf.put(AnimalKind.HORSE, 10);
        wolf.put(AnimalKind.DEER, 15);
        wolf.put(AnimalKind.RABBIT, 60);
        wolf.put(AnimalKind.MOUSE, 80);
        wolf.put(AnimalKind.GOAT, 60);
        wolf.put(AnimalKind.SHEEP, 700);
        wolf.put(AnimalKind.PIG, 15);
        wolf.put(AnimalKind.BUFFALO, 10);
        wolf.put(AnimalKind.DUCK, 40);
        predators.put(AnimalKind.WOLF, wolf);
        Map<AnimalKind, Integer> snake = new HashMap<>();
        snake.put(AnimalKind.FOX, 15);
        snake.put(AnimalKind.RABBIT, 20);
        snake.put(AnimalKind.MOUSE, 40);
        snake.put(AnimalKind.DUCK, 10);
        predators.put(AnimalKind.SNAKE, snake);
        Map<AnimalKind, Integer> fox = new HashMap<>();
        fox.put(AnimalKind.RABBIT, 70);
        fox.put(AnimalKind.MOUSE, 90);
        fox.put(AnimalKind.DUCK, 600);
        fox.put(AnimalKind.CATERPILLAR, 40);
        predators.put(AnimalKind.FOX, fox);
        Map<AnimalKind, Integer> bear = new HashMap<>();
        bear.put(AnimalKind.SNAKE, 80);
        bear.put(AnimalKind.HORSE, 40);
        bear.put(AnimalKind.DEER, 80);
        bear.put(AnimalKind.RABBIT, 80);
        bear.put(AnimalKind.MOUSE, 90);
        bear.put(AnimalKind.GOAT, 70);
        bear.put(AnimalKind.SHEEP, 70);
        bear.put(AnimalKind.PIG, 50);
        bear.put(AnimalKind.BUFFALO, 20);
        bear.put(AnimalKind.DUCK, 10);
        predators.put(AnimalKind.BEAR, bear);
        Map<AnimalKind, Integer> eagle = new HashMap<>();
        eagle.put(AnimalKind.FOX, 10);
        eagle.put(AnimalKind.RABBIT, 90);
        eagle.put(AnimalKind.MOUSE, 90);
        eagle.put(AnimalKind.DUCK, 80);
        predators.put(AnimalKind.EAGLE, eagle);
        Map<AnimalKind, Integer> mouse = new HashMap<>();
        mouse.put(AnimalKind.CATERPILLAR, 90);
        predators.put(AnimalKind.MOUSE, mouse);
        Map<AnimalKind, Integer> pig = new HashMap<>();
        pig.put(AnimalKind.CATERPILLAR, 90);
        predators.put(AnimalKind.PIG, mouse);
        Map<AnimalKind, Integer> duck = new HashMap<>();
        duck.put(AnimalKind.CATERPILLAR, 90);
        predators.put(AnimalKind.DUCK, duck);
    }

    // Мапа в
    // либо обычный цикл
}
