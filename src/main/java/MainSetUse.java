import java.util.Iterator;
import java.util.TreeSet;

public class MainSetUse {
    public static void main(String[] args) {
        printOriginalChars("performance");
        printReverseOrder("apple kiwi banana melon grape apple lemon cherry melon");
    }


    public static void printOriginalChars(String s) {
        TreeSet<Character> set = new TreeSet<>();
        for (int i = 0; i< s.length(); i++){
            char sym = s.charAt(i);
            set.add(sym);
        }
        for (char c : set) {
            System.out.println(c);
        }
    }

    public static void printReverseOrder(String s) {
        // 3way:  create Class ComparatorStringsReverse
        //ComparatorStringsReverse comp  = new ComparatorStringsReverse(comp);
        ComparatorStringsReverse comp  = new ComparatorStringsReverse(); //create a variable Comparator
        String[] ar = s.split(" ");
        TreeSet<String> set = new TreeSet<>();  // in () place comparator as a parameter
        for (String str: ar) {   //set.addAll(Arrays.asList(ar));
            set.add(str);
        }
//4 way:
        Iterator<String> iter = set.descendingIterator();
        while (iter.hasNext()){
            System.out.println(iter.next());
        }


//        for (String str: set) {
//            System.out.println(str);
//        }


//2 way
        // 2 way  set.descendingSet();
        //System.out.println(set.descendingSet());

// 1  way:      Object[] arr = set.toArray();
//        for (int i= arr.length-1; i>=0; i--){
//            System.out.println(arr[i]);
//        }
    }
}
/*
public static void printOriginalChars(String s)
TreeSet<Characters> set;
s = "performance"
print in column unic letters by one
a
c
e
f
m
n
o
p
r
 */

/*
 public static void printReverseOrder(String s)
s="apple kiwi banana melon grape apple lemon cherry melon"
melon
kiwi
grape
cherry
banana
apple
 */