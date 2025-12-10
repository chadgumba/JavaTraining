package com.bpi.M2_ACTIVITY6;

public class Car extends Vehicle {
	
	public Car (int numWheels, String brand) {
		this.setNumberOfWheels(numWheels);
		this.setBrand(brand);
	}

	@Override
	public void refuel() {
		// TODO Auto-generated method stub
		System.out.println("Refuelling " + this.getNumberOfWheels() + "-wheeler " + this.getBrand() + " Car...");

	}

	@Override
	void startEngine() {
		// TODO Auto-generated method stub
		System.out.println("Starting Engine of " + this.getNumberOfWheels() + "-wheeler " + this.getBrand() + " Car.");

	}
	
	@Override
	void destroy() {
		System.out.println("Destroying " + this.getNumberOfWheels() + "-wheeler " + this.getBrand() + " Car." );
			
	}

}
