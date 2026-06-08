import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class MainPersonSet {
    public static void main(String[] args) {
        Person p1 = new Person("Alice", 101, 25.0);
        System.out.println(p1.hashCode()); //hashCode from Object not from Person, for link p1
        Person p2 = new Person("Bob", 102, 31.0);
        Person p3 = new Person("Charlie", 103, 22.0);
        Person p4 = new Person("Diana", 104, 28.0);
        Person p5 = new Person("Ethan", 105, 35.0);
        Person p6 = new Person("Fiona", 106, 29.0);
        Person p7 = new Person("George", 107, 41.0);
        Person p8 = new Person("Alice", 101, 25.0);
        //hashCode from Object not from Person, for link p8
        //that's why haschCodes for p1 and p2 are different ->
        // in Class Person we must override hashCode
        System.out.println(p8.hashCode());
        Person p9 = new Person("Alice", 112, 55.5);
        System.out.println(p9.hashCode());


        LinkedHashSet<Person> dset = new LinkedHashSet<>();
        dset.add(p1);
        dset.add(p2);
        dset.add(p3);
        dset.add(p4);
        dset.add(p5);
        dset.add(p6);
        dset.add(p7);
        dset.add(p8);
        dset.add(p9);

        System.out.println(dset);
        printPersonsSet(dset);

        TreeSet<Person> tset = new TreeSet<>();
        tset.add(p1);
        tset.add(p2);
        tset.add(p3);
        tset.add(p4);
        tset.add(p5);
        tset.add(p6);
        tset.add(p7);
        tset.add(p8);
        tset.add(p9);

        System.out.println(tset);
        printPersonsSet(tset);
    }

    private static void printPersonsSet(Set<Person> set) {
        for (Person p: set) {
            System.out.println(p);
        }
        System.out.println("**********************************************");
    }

}
/*

Class Car

String model;
int year;
int regNum;


MainSetCars

1. creat HashSet<Car> and TreeSet<Car>

2. printCarSet();


 */