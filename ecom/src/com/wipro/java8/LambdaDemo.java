package com.wipro.java8;
@FunctionalInterface
interface Calculate{
	public void add(int a, int b);
	public default void display() {
		System.out.println("From display");
	}
	public static void print() {
		System.out.println("From print()..");
	}
}

public class LambdaDemo {

	public static void main(String[] args) {
		Calculate c =(a, b)-> System.out.println("Sum: "+(a+b));
		c.add(44,10);
		Calculate c1=(a, b) -> System.out.println("Differ:"+ (a-b));
		c1.add(44, 20);
		c.display();
		Calculate.print();
		// TODO Auto-generated method stub

	}

}
