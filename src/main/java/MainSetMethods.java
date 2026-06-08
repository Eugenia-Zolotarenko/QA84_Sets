import java.util.LinkedHashSet;
import java.util.TreeSet;

public class MainSetMethods {
    public static void main(String[] args) {
       // LinkedHashSet<String> set = new LinkedHashSet<>();
        TreeSet<String> set = new TreeSet<>();
        set.add("banana");
        set.add("kiwi");
        set.add("grape");
        set.add("apple");
        set.add("orange");
        set.add("lemon");
        set.add("banana");

        System.out.println(set);

        System.out.println("Size set: " + set.size());

        System.out.println("set contains apple: "+ set.contains("apple"));
        System.out.println("set contains melon: "+ set.contains("melon"));
        System.out.println("set is empty: "+ set.isEmpty());
        set.remove("kiwi");
        System.out.println(set);
        set.remove("melon");

        Object[] ar = set.toArray();

        for (String s: set){
            System.out.print(s + " ");
        }
        System.out.println();


        for(int i = ar.length-1; i>=0; i--){
            System.out.print(ar[i] + " ");
        }
        System.out.println();
    }
}
