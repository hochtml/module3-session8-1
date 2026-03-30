package Ex8_1;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Animals> animalsList = new ArrayList<>();

        animalsList.add(new Dog("Buddy", 3, "Golden Retriever"));
        animalsList.add(new Cat("Kitty", 2, "White"));
        animalsList.add(new Dog("Max", 5, "Bulldog"));
        animalsList.add(new Cat("Mimi", 1, "Black"));

        // Hiển thị thông tin
        for (Animals animal : animalsList) {
            System.out.println("-----");
            animal.displayInfo();
            System.out.println("Âm thanh: " + animal.makeSound());
        }
    }
}