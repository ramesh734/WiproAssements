package com.wip.view;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;
import java.util.function.BiPredicate;

import com.wip.controller.ProductController;
import com.wip.controller.ProductInterface;
import com.wip.exception.UserNotFoundException;

public class MainClass {
	public void run1() {
		System.out.println("Welcome to Ecommerce - App !!");
		ProductInterface pc = new ProductController();
		Scanner sc = new Scanner(System.in);
		String continueChoice=null;
		do {
			System.out.println("Enter your choice:");
			System.out.println("1. Add Product");
			System.out.println("2. View Product");
			System.out.println("3. Add Elec. Product");
			System.out.println("4. View Elec. Product");
			System.out.println("5. Update Product");
			System.out.println("6. Delete Product");
			System.out.println("7. Insert Product via Procedure");
			System.out.println("8. Product Name with ID");
			int choice = sc.nextInt();
			switch (choice) {
			case 1: {
				pc.addProduct();
				break;
			}
			case 2: {

				pc.viewProduct();
				break;
			}
			case 3: {

				pc.viewProduct();
				break;
			}
			case 4: {

				pc.viewProduct();
				break;
			}
			case 5: {

				pc.updateProduct();
				break;
			}
			case 6: {

				pc.deleteProduct();
				break;
			}
			case 7:{
				pc.insertProductUsingProcedure();
				break;
				
			}
			case 8:{
				pc.productNameUsingId();
				break;
			}
			default: {
				System.out.println("Choose the right choice ....");
			}
			}
			System.out.println("Do u wanna to continue? Y or y");
			continueChoice = sc.next();
		} while (continueChoice.equals("Y") || continueChoice.equals("y"));
		
		System.out.println("Thanks for using the system...");
		System.exit(0);
	}
	


	public static void main(String[] args) throws IOException {
		MainClass mc = new MainClass();	
		try {
			InputStreamReader isr = new InputStreamReader(System.in);
			BufferedReader br = new BufferedReader(isr);
			int attempts = 0;
			BiPredicate<String, String>pc = (username,password)->{
				return username.equals("admin")&& password.equals("admin@123");
			};
			while(attempts < 2) {
				System.out.println("Enter Username:");
				String un = br.readLine();
				System.out.println("Enter Password:");
				String pwd = br.readLine();
				
					if(pc.test(un,pwd)) {
						System.out.println("Welcome");
						mc.run1();
					}else {
						attempts++;
						if(attempts<2) {
							System.out.println("Try Again");
						}
					}
			}throw new UserNotFoundException("USER NOT FOUND IN DB");
			
	}catch(UserNotFoundException e) {
		System.out.println("UNF exception");
		e.printStackTrace();
	}
		
	}
}
					
					
				
				
			
		
		
	


