package collection;
import java.util.ArrayList;
import java.util.Collections;

public class CompareString {

    public static void main(String[] args) {

        ArrayList<Employeee> em = new ArrayList<>();

        em.add(new Employeee(103, "Dingiluuuu", "O+"));
        em.add(new Employeee(102, "Dingaa", "A+"));
        em.add(new Employeee(101, "Dingaa", "A-"));

        System.out.println("Before Sorting:");
        for (Employeee e : em) {
            System.out.println(e);
        }

        Collections.sort(em);

        System.out.println("--------------");
        System.out.println("After Sorting:");
        for (Employeee e : em) {
            System.out.println(e);
        }
    }
}

class Employeee implements Comparable<Employeee> {

    int id;
    String name;
    String bloodgroup;

    Employeee(int id, String name, String bloodgroup) {
        this.id = id;
        this.name = name;
        this.bloodgroup = bloodgroup;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + bloodgroup;
    }

    @Override
    public int compareTo(Employeee em) {
        return this.name.compareTo(em.name); // sort by name
    }
}
