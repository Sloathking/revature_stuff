package assignment.Deadlock;

public class Deadlock {
	
	public static void main(String[] args) {
		Object report = new Object();
		Object presentation = new Object();
		
		Thread analyst = new Thread(() -> {
		    synchronized (report) {
		        System.out.println("Analyst: locked the report");
		
		        try {
		            Thread.sleep(100);
		        } catch (InterruptedException e) {
		            Thread.currentThread().interrupt();
		        }
		
		        System.out.println("Analyst: waiting for the presentation");
		        synchronized (presentation) {
		            System.out.println("Analyst: updated both documents");
		        }
		    }
		}, "Analyst");
		
		Thread designer = new Thread(() -> {
		    synchronized (presentation) {
		        System.out.println("Designer: locked the presentation");
		
		        try {
		            Thread.sleep(100);
		        } catch (InterruptedException e) {
		            Thread.currentThread().interrupt();
		        }
		
		        System.out.println("Designer: waiting for the report");
		        synchronized (report) {
		            System.out.println("Designer: updated both documents");
		        }
		    }
		}, "Designer");
		
		analyst.start();
		designer.start();
	}
	
}
