import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class Practicw243 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> values = new ArrayList<Integer>();

        values.add(sc.nextInt());
        values.add(sc.nextInt());
        values.add(sc.nextInt());

        int target = sc.nextInt();

        System.out.println(Collections.frequency(values, target));

        sc.close();
    }
}