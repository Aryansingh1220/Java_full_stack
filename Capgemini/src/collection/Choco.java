package collection;
import java.util.*;

public class Choco {

    public static void main(String[] args) {

        ArrayList<ChocoD> l1 = new ArrayList<>();

        l1.add(new ChocoD(101, "Kitkat", 100));
        l1.add(new ChocoD(104, "Perk", 80));
        l1.add(new ChocoD(103, "5 Star", 50));
        l1.add(new ChocoD(102, "Dairy Milk", 180));

        System.out.println("Before Sorting:");
        System.out.println(l1);

        Collections.sort(l1); // sort by id

        System.out.println("After Sorting:");
        System.out.println(l1);
    }
}

class ChocoD implements Comparable<ChocoD> {

    int id;
    String name;
    int price;

    ChocoD(int id, String name, int price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    int getId() {
        return id;
    }

    String getName() {
        return name;
    }

    int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + price;
    }

    @Override
    public int compareTo(ChocoD c) {
        return this.id - c.id; // sort by id
    }
}
