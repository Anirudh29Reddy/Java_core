package com.anirudh.training;

public abstract class Vehicle {
	abstract void startEngine();
	abstract void stopEngine();
}

class Car extends Vehicle {

	@Override
	void startEngine() {
		System.out.println("Start the vehicle engine ");
		
	}

	@Override
	void stopEngine() {
		System.out.println("Stop the vehicle engine");
		
	}
	
}

class Motorcycle extends Vehicle {

	@Override
	void startEngine() {
		System.out.println("Start the motorcycle engine");
		
	}

	@Override
	void stopEngine() {
		System.out.println("Stop the motorcycle engine");
		
	}
	
}