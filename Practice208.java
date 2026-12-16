import java.util.ArrayList;
import java.util.Scanner;

class Practice208 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String firstCity = sc.next();
        String secondCity = sc.next();

        ArrayList<String> cities = new ArrayList<String>();

        cities.add(firstCity);
        cities.add(secondCity);

        System.out.println(cities);

        sc.close();
    }
}
