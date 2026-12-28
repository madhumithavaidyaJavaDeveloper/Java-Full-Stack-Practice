package com.madhu;

public class Delivery {

	public static void main(String[] args) {
		DeliveryService order = new 	ExpressDelivery();
		order.dispatch();

	}

}
class DeliveryService{
	public void dispatch() {
		System.out.println("Dispatching package via standard ground courier");
	}
}
class ExpressDelivery extends DeliveryService{
	@Override
	public void dispatch() {
		System.out.println("Dispatching package same day via air courier");
	}
}
