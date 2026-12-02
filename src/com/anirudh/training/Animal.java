package com.anirudh.training;

public abstract class Animal {
	abstract void Sound(); 
}

class Bird extends Animal {
	
	void Sound() {
		System.out.println("Kakaooo");
	}
}

class Cat extends Animal {
	
	void Sound( ) {
		System.out.println("Meowwww");
	}
}
