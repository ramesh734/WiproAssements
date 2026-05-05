package com.wip.controller;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import com.wip.dao.ProductDao;
import com.wipro.java8.Product;

public class ProductController implements ProductInterface {

	Product pr; // Class Instantiation
	Scanner sc = new Scanner(System.in);
	List<Product> prList = new ArrayList<>();
	ProductDao dao = new ProductDao();

	public void addProduct() {
		pr = new Product();
		System.out.println("Enter the Prod ID:");
		int prid = sc.nextInt();
		pr.setPid(prid);

		System.out.println("Enter the Prod Name:");
		String prName = sc.next();
		pr.setPname(prName);
		// pr = new Product(prid,prName);

		prList.add(pr);
		dao.insertProduct(pr);
		System.out.println("Product Added Successfully !!!");

	}

	public void viewProduct() {
//		System.out.println(pr.getPid() + " -- " + pr.getPname());
		System.out.println(prList);
//		Iterator itlist  = prList.iterator();
//		while(itlist.hasNext()) {
//			System.out.println(itlist.next());
//		}
		prList.forEach ((prList)->System.out.println(prList));;
		dao.retrieveProducts();
	}

	public void updateProduct() {
		pr=new Product();
		System.out.println("Enter the Prod ID:");
		int prid = sc.nextInt();
		pr.setPid(prid);
		
		System.out.println("Enter the Prod Name:");
		String prName = sc.next();
		pr.setPname(prName);
		prList.add(pr);
		
		dao.updateProduct(pr);
	}

	public void deleteProduct() {
		pr=new Product();
		System.out.println("Enter Product Id");
		int prid = sc.nextInt();
		pr.setPid(prid);
		dao.deleteProduct(pr);
	}
	public void insertProductUsingProcedure() {
		pr = new Product();
		System.out.println("Enter the Prod ID:");
		int prid = sc.nextInt();
		pr.setPid(prid);

		System.out.println("Enter the Prod Name:");
		String prName = sc.next();
		pr.setPname(prName);
		dao.insertProductUsingProcedure(pr);
		System.out.println("Product Added Successfully via Procedure!!!");
	}
	public void productNameUsingId() {
		pr=new Product();
		System.out.println("Enter the Prod ID:");
		int prid = sc.nextInt();
		dao.productNameUsingId(pr);
	}

}
