package com.anirudh.training;

public class Automobile {
	Vehicle vehicle;  //this is the Vehicle datatype on left and reference on right
	Automobile(Vehicle vehicle) {
		this.vehicle = vehicle;
	}
	void startEngine() {
		vehicle.startEngine();
	}
	void stopEngine() {
		vehicle.stopEngine();
	}
}