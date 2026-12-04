package assignment.ProducerConsumer;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

class Bakery {
    private final Queue<String> shelf = new LinkedList<>();
    private final int capacity;

    public Bakery(int capacity) {
        this.capacity = capacity;
    }

    public synchronized void produce(String bread) throws InterruptedException {
        while (shelf.size() == capacity) {
            System.out.println("Shelf is full. The baker is waiting...");
            wait();
        }

        shelf.add(bread);
        System.out.println("Baker produced: " + bread +
                " | Shelf size: " + shelf.size());

        notifyAll();
    }

    public synchronized String consume() throws InterruptedException {
        while (shelf.isEmpty()) {
            System.out.println("Shelf is empty. The customer is waiting...");
            wait();
        }

        String bread = shelf.remove();
        System.out.println("Customer consumed: " + bread +
                " | Shelf size: " + shelf.size());

        notifyAll();
        return bread;
    }
}

class Baker implements Runnable {
    private final Bakery bakery;
    private final String[] breads =
            {"White bread", "Brown bread", "Sourdough", "Bagel"};
    private final Random rand = new Random();

    public Baker(Bakery bakery) {
        this.bakery = bakery;
    }

    @Override
    public void run() {
        try {
        	while(true) {
        		int i = rand.nextInt(breads.length);
				bakery.produce(breads[i]);
//        		if (Math.random() > 0.5f) {
//		    		int i = rand.nextInt(breads.length);
//					bakery.produce(breads[i]);
//        		}
//        		else
//        			System.out.println("Baker fell asleep");
    			Thread.sleep(500);
        	}
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }
    }
}

class Customer implements Runnable {
    private final Bakery bakery;

    public Customer(Bakery bakery) {
        this.bakery = bakery;
    }

    @Override
    public void run() {
        try {
            while (true) {
//            	bakery.consume();
            	if (Math.random() < 0.5)
            		bakery.consume();
            	else 
            		System.out.println("Consumer found nothing they wanted.");
                Thread.sleep(500);
            }
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }
    }
}

public class ProducerConsumer {
    public static void main(String[] args) {
        Bakery bakery = new Bakery(3);

        Thread bakerThread = new Thread(new Baker(bakery), "Baker");
        Thread customerThread = new Thread(new Customer(bakery), "Customer");

        bakerThread.start();
        customerThread.start();
    }
}
