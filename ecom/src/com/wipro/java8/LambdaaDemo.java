package com.wipro.java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.Supplier;

public class LambdaaDemo {

	public static void main(String[] args) {
		//java 8 way 1
		/*Runnable r =()-> {
				Task t = new Task();
				t.print();
			};Thread t1 = new Thread(r);
		      t1.start();
		      //java8 way2
		      
		      Thread t2 = new Thread(()->{
		    	  Task t = new Task();
		    	  t.print();
		      });t2.start();
		      //java8 way3 
		      new Thread(()->{
		    	  Task t = new Task();
		    	  t.print();
		      }).start();
		      //java8 way4
		      new Thread(()->{ new Task().print();
		      }).start();
		      //java8 way5 -- Method Reference
		      new Thread(new Task()::print).start();*/
		Product p1=new Product(11, "TV");
		Product p2=new Product(21, "AC");
		Product p3=new Product(31, "AV");
		List<Product> prList = new ArrayList<Product>();
		prList.add(p1);
		prList.add(p2);
		prList.add(p3);
		System.out.println(prList);
		List<Product> pr1List =  Arrays.asList(p1,p2,p3);
		System.out.println(pr1List);
		pr1List.forEach((li)->System.out.println(li));
		BiPredicate<String, String>pr1 = (un, pwd)->{
			return un.equals("admin")&& pwd.equals("admin@123");
		};
			System.out.println(pr1.test("admin","admin@123"));
			Supplier<Product> s = ()-> {
				return new Product(15,"Desktop");
			};
			System.out.println(s.get());
		
		      
		      
		      
		      
		
		
		
		
		
		
		
		
		/*//java7 way 1
		Task t = new Task();
		t.print();
		//way 2 in java 7
	MyThread mt=new MyThread();
	Thread t1=new Thread(mt);
	t1.start();
	//way 3 in java 7
	Runnable r = new Runnable() {
		@Override
		public void run() {
			Task t = new Task();
			t.print();
		}
	};Thread t2 = new Thread(r);
	t2.start();
*/
	}

}
