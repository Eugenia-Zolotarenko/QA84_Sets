import java.util.*;

public class MainJavaSets {
    public static void main(String[] args) {
        String s1 = "banana";
        System.out.println(s1.hashCode());
        String s2 = "apple";
        System.out.println(s2.hashCode());

        String s3 = "kiwi";
        System.out.println(s3.hashCode());

        String s4 = "grape";
        System.out.println(s4.hashCode());
        String s5 = "melon";
        System.out.println(s5.hashCode());

        String s6 = "lemon";
        System.out.println(s6.hashCode());
        System.out.println("Hash lemon: " + s6.hashCode());

        String s7 = new String("Lemon");
        System.out.println("Hash lemon new String: " + s7.hashCode());

        Object s8 = "lemon";
        System.out.println("Hash lemon Object: " + s8.hashCode());

        HashSet<String> hset = new HashSet<>();
        hset.add(s2);
        hset.add(s1);
        hset.add(s3);
        hset.add(s4);
        hset.add(s5);
        hset.add(s6);
        hset.add(s7);
        System.out.println(hset);

        LinkedHashSet<String> lset = new LinkedHashSet<>();
        lset.add(s2);
        lset.add(s1);
        lset.add(s3);
        lset.add(s4);
        lset.add(s5);
        lset.add(s6);
        lset.add(s7);
        System.out.println(lset);

        TreeSet<String> tset = new TreeSet<>();
        tset.add(s2);
        tset.add(s1);
        tset.add(s3);
        tset.add(s4);
        tset.add(s5);
        tset.add(s6);
        tset.add(s7);
        System.out.println(tset);
    }
}
