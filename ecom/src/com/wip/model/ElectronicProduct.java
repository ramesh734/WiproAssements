package com.wip.model;

import com.wipro.java8.Product;

public class ElectronicProduct extends Product {
	int warrenty;

	public int getWarrenty() {
		return warrenty;
	}

	public void setWarrenty(int warrenty) {
		this.warrenty = warrenty;
	}

	@Override
	public String toString() {
		return "ElectronicProduct [PID=" + getPid()+ ",Pname ="+ getPname()+", warrenty=" + warrenty + "]";
	}

}
