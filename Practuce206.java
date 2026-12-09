
import java.util.Scanner;

class Counter {
    private int value;

    Counter(int initial) {
        value = initial;
    }

    synchronized void increment() {
        value++;
    }

    synchronized int getValue() {
        return value;
    }
}

class CounterWorker extends Thread {
    private Counter counter;

    CounterWorker(Counter counter) {
        this.counter = counter;
    }

    public void run() {
        counter.increment();
    }
}

class Practice206 {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Counter shared = new Counter(n);

        CounterWorker t1 = new CounterWorker(shared);
        CounterWorker t2 = new CounterWorker(shared);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Total: " + shared.getValue());

        sc.close();
    }
}
