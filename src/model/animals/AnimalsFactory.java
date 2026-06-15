package model.animals;

import model.Animal;
import model.AnimalKind;

import static model.AnimalKind.*;

public class AnimalsFactory {
    public AnimalsFactory() {
    }

    public static Animal create(AnimalKind animalKind, int x, int y) {
        switch (animalKind) {
            case WOLF:
                return new Wolf(x, y);
            case SNAKE:
                return new Snake(x, y);
            case FOX:
                return new Fox(x, y);
            case BEAR:
                return new Bear(x, y);
            case EAGLE:
                return new Eagle(x, y);
            case HORSE:
                return new Horse(x, y);
            case DEER:
                return new Deer(x, y);
            case RABBIT:
                return new Rabbit(x, y);
            case MOUSE:
                return new Mouse(x, y);
            case GOAT:
                return new Goat(x, y);
            case SHEEP:
                return new Sheep(x, y);
            case PIG:
                return new Pig(x, y);
            case BUFFALO:
                return new Buffalo(x, y);
            case DUCK:
                return new Duck(x, y);
            case CATERPILLAR:
                return new Caterpillar(x, y);
            default:
                System.out.println("Данный тип животных не добавлен в конфигурацию");
                return null;
        }
    }
}
