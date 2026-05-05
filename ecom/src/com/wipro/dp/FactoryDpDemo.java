package com.wipro.dp;
interface Payment {
	public void pay(double amount);
}

class CreditCard implements Payment {

	@Override
	public void pay(double amount) {

		System.out.println("Paid " + amount + " by using CC");
	}

}

class Gpay implements Payment {

	@Override
	public void pay(double amount) {
		System.out.println("Paid " + amount + " by using Gpay");

	}

}
class Wallet implements Payment{

	@Override
	public void pay(double amount) {
		System.out.println("Paid " + amount + " by using Wallet");
	}
	
}
class PaymentFactory {

	public static Payment getPayment(String type) {

		if (type == null)
			return null;

		switch (type.toUpperCase()) {
		case "CC": {
			return new CreditCard();

		}
		case "GPAY": {

			return new Gpay();

		}
		case "WALLET":{
			return new Wallet();
		}
		default: {
			throw new IllegalArgumentException("Invalid Payment Type");

		}
		}

	}
}

public class FactoryDpDemo {

	public static void main(String[] args) {
		Payment pa = PaymentFactory.getPayment("cc");
		pa.pay(45000);

		Payment pb = PaymentFactory.getPayment("Gpay");
		pb.pay(5000);
		Payment pc = PaymentFactory.getPayment("wallet");
		pc.pay(10000);
		

	}

}
