package com.cts.CustomerQueue;
import java.util.LinkedList;
import java.util.Queue;

public class CustomerQueue {

	private final Queue<Customer> customers = new LinkedList<>();
	
	private int totalRequestsProcessed;
	
	public void addCustomer(Customer customer) {
	    customers.offer(customer);
	}
	
	public Customer respondToNextCustomer() {
		Customer customer = customers.poll();
	
		if (customer != null)
	        totalRequestsProcessed++;
	
		return customer;
	}
	
	public Customer peekNextCustomer() {
	    return customers.peek();
	}
	
	public int getTotalRequestsProcessed() {
	    return totalRequestsProcessed;
	}
	
	public boolean isEmpty() {
	    return customers.isEmpty();
	}
	
	public int size() {
	    return customers.size();
	}
	
	public static void main(String[] args) {
	    CustomerQueue queue = new CustomerQueue();
	
	    queue.addCustomer(new Customer(1, "Alice", "12 Main Street", 101));
	    queue.addCustomer(new Customer(2, "Bob", "34 Oak Avenue", 102));
	    queue.addCustomer(new Customer(3, "Carol", "56 Pine Road", 103));
	    queue.addCustomer(new Customer(4, "Steve", "72 Tuff Street", 104));
	    queue.addCustomer(new Customer(5, "Amanda", "69 Sticks Road", 105));
	
	    while (!queue.isEmpty()) {
	        Customer customer = queue.respondToNextCustomer();

	        System.out.println(
	            "Responding to " + customer.getName()
	            + " for request " + customer.getRequestNumber()
	        );
	    }

	    System.out.println("Total requests processed: " + queue.getTotalRequestsProcessed());
	}
}
