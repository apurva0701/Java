import java.util.Scanner;

class MessageWorker extends Thread {
    private String message;
    private int count;

    MessageWorker(String message, int count) {
        this.message = message;
        this.count = count;
    }

    public void run() {
        for (int i = 1; i <= count; i++) {
            System.out.println(message);
        }
    }
}

class Practice202 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String message = sc.nextLine();
        int count = sc.nextInt();

        MessageWorker worker = new MessageWorker(message, count);
        worker.start();

        sc.close();
    }
}
