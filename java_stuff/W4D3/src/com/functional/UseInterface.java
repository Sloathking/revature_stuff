package com.functional;

public class UseInterface implements MyInterface, YourInterface {
	
	public static void main(String[] args) {
		UseInterface ui = new UseInterface();
		System.out.println(ui.getInterestTotal());
		ui.show();
		System.out.println(MyInterface.count);
		MyInterface.print();
		ui.printInterest();
//		ui.display();
	}

	@Override
	public double getInterestTotal() {
		// TODO Auto-generated method stub
		return 5.5;
	}

	@Override
	public void printInterest() {
		// TODO Auto-generated method stub
		System.out.println(getInterestTotal());
	}


//	@Override
//	public void display() {
//		// TODO Auto-generated method stub
//		System.out.println("Welcome to BANK!");
//	}

}
