import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class DescendingOrder implements Comparator<Integer> {
    public int compare(Integer a, Integer b) {
        return b.compareTo(a);
    }
}

class Practice246 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<Integer>();

        numbers.add(sc.nextInt());
        numbers.add(sc.nextInt());
        numbers.add(sc.nextInt());

        Collections.sort(numbers, new DescendingOrder());

        System.out.println(numbers);

        sc.close();
    }
}