package com.loanapplication;

import java.util.Scanner;

public class CarLoan implements Loan{
	static Scanner sc = new Scanner(System.in);
	String name;
	int age;
	double sal;
	Long phone;
	String pan;
	int cibil;
	String aadhaar;

	public static void main(String[] args) {
		System.out.println("============= CAR LOAN ==============");

		Loan l1 = new CarLoan();

		l1.getCustomerName();
		l1.getCustomerAge();
		l1.getCustomerSalary();
		l1.getCustomerPhone();
		l1.customerCibil();
		l1.isvalidPan();
		l1.isvalidAdhar();

		if (l1.checkEligibility()) {
		    System.out.println("\nCongratulations! You are Eligible for Car Loan.");
		} else {
		    System.out.println("\nSorry! You are NOT Eligible for Car Loan.");
		}
		

	}

	@Override
	public void getCustomerName() {
		System.out.println("Enter Name :");
		name = sc.next();

	}

	@Override
	public void getCustomerAge() {
		System.out.println("Enter Age :");
		age = sc.nextInt();

	}

	@Override
	public void getCustomerSalary() {
		System.out.println("Enter Salary :");
		sal = sc.nextDouble();

	}

	@Override
	public void getCustomerPhone() {
		System.out.println("Enter Mobile Number");
		phone = sc.nextLong();

	}

	@Override
	public void isvalidPan() {

		System.out.print("Enter PAN Number : ");
		pan = sc.next();

	}

	@Override
	public void isvalidAdhar() {

		System.out.print("Enter Aadhaar Number : ");
		aadhaar = sc.next();

	}

	@Override
	public void customerCibil() {

		System.out.print("Enter CIBIL Score : ");
		cibil = sc.nextInt();

	}

	@Override
	public boolean checkEligibility() {

	    if (age < 21 || age > 65) {
	        System.out.println("Age must be between 21 and 65 years.");
	        return false;
	    }

	    if (sal < 30000) {
	        System.out.println("Monthly salary must be at least ₹30,000.");
	        return false;
	    }

	    if (cibil < 700) {
	        System.out.println("CIBIL score must be at least 700.");
	        return false;
	    }

	    if (pan.length() != 10) {
	        System.out.println("PAN number must contain exactly 10 characters.");
	        return false;
	    }

	    if (String.valueOf(phone).length() != 10) {
	        System.out.println("Mobile number must contain exactly 10 digits.");
	        return false;
	    }

	    if (aadhaar.length() != 12) {
	        System.out.println("Aadhaar number must contain exactly 12 digits.");
	        return false;
	    }

	    return true;
	}

}
