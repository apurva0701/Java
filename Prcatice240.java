import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class Practice240 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> scores = new ArrayList<Integer>();

        scores.add(sc.nextInt());
        scores.add(sc.nextInt());
        scores.add(sc.nextInt());

        Collections.sort(scores);

        System.out.println(scores);

        sc.close();
    }
}