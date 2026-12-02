package com.anirudh.training;

public class Action {
	Animal animal;
	Action(Animal animal){
		this.animal = animal;
	}
	
	void makeSound() {
		animal.Sound();    
	}
}
