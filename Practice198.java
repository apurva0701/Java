import java.util.Scanner;

class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

class Practice198 {
    static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();

        try {
            validateAge(age);
            System.out.println("Registration approved");
        } catch (InvalidAgeException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        System.out.println("Completed");
        sc.close();
    }
}
