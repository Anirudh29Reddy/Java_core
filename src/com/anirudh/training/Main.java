package com.anirudh.training;
import java.util.Arrays;
import java.util.Scanner;
 
public class Main {
	public static void main(String[] args) {
	
//		Library library = new Library();
//		library.setBookTitle("Venusia");
//		library.setAuthorsName("Reddy");
//		library.setPagesNo(199);
//		library.displayBookDetails();
		
		
//		Scanner scanner = new Scanner(System.in);
//		System.out.println("Give me your office name");
//		String officeName = scanner.next();
//		System.out.println("give me your employee name");
//		String employeeName = scanner.next();
//		System.out.println("give me your office address");
//		String officeAddress = scanner.next();
//		System.out.println("tell me the amount of hours your worked");
//		int hoursWorked = scanner.nextInt();
//		Office office = new Office();
//		office.setOfficeBranchName(officeName);
//		office.setEmployeeName(employeeName);
//		office.setOfficeLocationAdd(officeAddress);
//		office.setEmpHoursWorked(hoursWorked);
//		
//		String companyBranchinfo = office.getOfficeBranchName() + " " + office.getOfficeLocationAdd();
//		String employeeFullName = office.getEmployeeName();
//		int employeeHoursWorked = office.getEmpHoursWorked();
//		int payPerHour = 25;
//		int totalPay = employeeHoursWorked * payPerHour;
//		
//		System.out.println(companyBranchinfo);
//		System.out.println(employeeFullName);
//		System.out.println(employeeHoursWorked);
//		System.out.println(totalPay);
//		
//		scanner.close();
		
		
		
//		
//	String[] models = {"iphone1", "iphone2", "iphone3", "iphone4", "iphone5" };
//	String[] ramMemory = {"128gb", "256gb" };
//	int[] priceValue = {1000 , 1200, 1300, 1400, 1500, };
//	int[] memoryPrice = { 128 , 256 };
//	Scanner scanner = new Scanner(System.in);
//	System.out.println("Which Iphone Model Do you want to choose?");
//	String userModelValue = scanner.next();
//	System.out.println("Which iphone memory do you want to choose?");
//	String userRamMemory = scanner.next();
//	int modelPrice = 0;
//	for (int i = 0;i <5;i++) {
//		if (userModelValue.equals(models[i])) {
//			modelPrice = priceValue[i];
//		} 
//	}
//	if (userRamMemory.equals(ramMemory[0])) {
//		System.out.println(modelPrice + memoryPrice[0] );
//	}
//	else {
//		System.out.println(modelPrice + memoryPrice[1] );
//	}
//	
//	scanner.close();

		
		
// Experiment of taking 2 variables and seeing what the output is (True)
//	String name  = "hello";
//	String nametwo = "anirudh";
//	System.out.println(name==nametwo);
	
//User came to buy 10 Iphones and to save user data models and ram data in an array
//	Scanner scanner  = new Scanner(System.in);
//		System.out.println( "How many iphones do you want to buy ?" );
//		int userIphonesNo = scanner.nextInt();
//		int i = 0;
//		String [] userIphoneModel = new String [userIphonesNo];
//		int [] userIphoneRam = new int [userIphonesNo];
//		String [] userIphoneColour = new String [userIphonesNo];
//		
//		for ( i = 0; i < userIphonesNo; i++) {
//			System.out.println("Which Iphone model do you want to choose?");
//			userIphoneModel[i] = scanner.next();
//			System.out.println("How much RAM do you want to choose for your iphone?");
//			userIphoneRam[i] = scanner.nextInt();
//			System.out.println("Which iphone colour do you want to choose?");
//			userIphoneColour[i] = scanner.next();
//		}
//		for (i = 0; i < userIphonesNo; i++) {
//		System.out.println(userIphoneModel[i] + " " + userIphoneColour[i] + " " + userIphoneRam[i] );
//		}
//	
//	scanner.close();
	
// Problem solving control statements q1 
//		Scanner scanner = new Scanner(System.in);
//		System.out.println("Give me a number of your own to find out if its even or odd number?");
//		int userInputNo = scanner.nextInt();
//		if (userInputNo % 2 == 0) {
//			System.out.println(userInputNo + " " + "is an Even number");
//		}
//		else if (userInputNo % 2 != 0) {
//			System.out.println(userInputNo + " " + "is an Odd number");
//		}
//		scanner.close();
		
// Problem solving control statements q2 find which number is bigger and print.
//		Scanner scanner = new Scanner(System.in);
//		System.out.println("Pick your favourite number");
//		int userInputOne = scanner.nextInt();
//		System.out.println("Pick another number you like");
//		int userInputTwo = scanner.nextInt();
//		if (userInputOne >= userInputTwo) {
//			System.out.println(userInputOne + " " + "is bigger");
//		}
//		else {
//			System.out.println(userInputTwo + " " + "is bigger");
//		}
//		scanner.close();
		
// Problem solving loops q3 printing 1 to 10
//		for (int i = 1; i <= 10; i ++) {
//			System.out.println(i);
//		}
		
// Problem solving loops q4
//		int n = 0;
//		Scanner scanner  = new Scanner(System.in);
//		System.out.println("pick a number you like to find the total");
//		int userInputSum = scanner.nextInt();
//		for (int i = 1; i <= userInputSum; i++) {
//			System.out.println(i);
//			n = n+i;
//		}
//		System.out.println(n);
//		scanner.close();
	
// Problem solving lopps q5 to print the multiplication table of a given number.
//		Scanner scanner  = new Scanner(System.in);
//		System.out.println("Give me a number you like to find its multiplication table");
//		int userInputTimes = scanner.nextInt();
//		for (int i = 1; i < 11; i++) {
//			System.out.println(i * userInputTimes);
//		}
//		scanner.close();
		
// Problem solving for Arrays q6 to print all elements of an array integer using loops
//		int[] arrayNumber = {0,1,2,3,4,5,6,7,8,9};
//		for (int i = 0; i < arrayNumber.length; i++) {
//			System.out.println(arrayNumber[i]);
//		}
		
		
// Problem solving for Arrays q7 to find sum of Array Elements
//		int [] arrayElementSum = {1,2,3,4,5};
//		int n = 0;
//		for (int i = 0; i < arrayElementSum.length; i++) {
//			n = arrayElementSum[i] + n;
//		}
//		System.out.println(n);
		
// Problem solving Arrays q8 finding largest element without using built-in sorting methods.
	
//Problem solving Arrays q11 create an array and add it by 1 each time.
//		int [] arrayNumbers = {0,1,2,3,4,5,6,7,8,9};
//		System.out.println(Arrays.toString(arrayNumbers));
//		for (int i = 0; i < arrayNumbers.length; i++) {
//			int newArrayNumbers = arrayNumbers[i] + 1;
//			 System.out.print(newArrayNumbers + " , " );
//		}
		
// Problem solving String reverse a string 
//		String name = "anirudh";
//		for (int i = 0; i<name.length(); i++) {
//			int index = name.length() - (i+1);
//			char character = name.charAt(index);
//			System.out.println(character);
//		}
		
// Problem get a number from user from 60-90 based on the given number print grade 
// criteria below 60 = fail , 60-69 = d , 70-79 = c, 80-89 = b, 90 = a.
// marks are below 0 or above 100 = invalid number. 
		
//		Scanner scanner = new Scanner(System.in);
//		System.out.println("Tell me the total marks you got so i can tell you the grade you got");
//		int totalMarks  = scanner.nextInt();
//		if (totalMarks < 0 && totalMarks > 100) { System.out.println("Invalid"); }
//		else if (totalMarks < 60 ) { System.out.println("Fail"); }
//		else if (totalMarks >= 60 && totalMarks < 70) { System.out.println("D"); }
//		else if (totalMarks >= 70 && totalMarks < 80) { System.out.println("C"); }
//		else if (totalMarks > 80 && totalMarks < 90) { System.out.println("B"); }
//		else if (totalMarks >= 90 && totalMarks <= 100) { System.out.println("A"); }
//		scanner.close();
		
// Find the second highest number in an array
		
//Write a Java program to create a base class Animal (Animal Family)with a method 
//called Sound(). Create two subclasses Bird and Cat. Override the Sound()
//method in each subclass to make a specific sound for each animal.
		
//		Animal animal = new Bird();
//		Animal animalone = new Cat();
//		animal.Sound();
//		animalone.Sound();
		
//		Action action = new Action(new Cat());
//		action.makeSound();
		
//Write a Java program to create a class Employee with a method called 
//calculateSalary(). Create two subclasses Manager and Programmer. 
//In each subclass, override the calculateSalary() method to calculate and 
//return the salary based on their specific roles.
		
//Write a Java program to create a Animal interface with a method 
//called bark() that takes no arguments and returns void. Create a Dog 
//class that implements Animal and overrides speak() to print "Dog is barking".
		
//		Plane plane = new Indigo();
//		plane.Takeoff();
		
//7. Write a Java program to create an abstract class Vehicle with abstract
//methods startEngine() and stopEngine(). Create subclasses Car 
//and Motorcycle that extend the Vehicle class and implement
//the respective methods to start and stop the engines for each vehicle type.
		
//	Car c = new Car();
//	c.startEngine();
//	c.stopEngine();
//	Motorcycle m = new Motorcycle();
//	m.startEngine();
//	m.stopEngine();
//	Automobile a = new Automobile(m);
//	a.startEngine();
//	a.stopEngine();
		
//		Bhai b = (num) -> {
//			if (num > 20){
//				return true;
//			} 
//			else {
//				return false;
//			}
//			
//		};
//		boolean bu = b.hero(11);
//		System.out.println(bu);
		
//		Square sq = (n) -> 	{ return n * n; };
//		
//		int s = sq.calculate(10);
//		System.out.println(s);
		
//		Greeting greet = () -> System.out.println("Hello");
//		greet.sayHello();
		
		StringLength sl = (str) -> {return str.length(); };
		int string = sl.getLength("broooooooooooo");
		System.out.println(string);
		
		NumberCheck numcheck = (n) -> {
			if (n % 2 == 0 ) {
				return "Even";
			}
			else {
				return "Odder";
			}
		};
		String dummynum = numcheck.check(20);
		System.out.println(dummynum);
		
		
 }
}


