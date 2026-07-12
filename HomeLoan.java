package com.loanapplication;

import java.util.Scanner;

public class HomeLoan implements Loan {
	static Scanner sc = new Scanner(System.in);
	String name;
	int age;
	double sal;
	Long phone;
	String pan;
	int cibil;
	String aadhaar;

	public static void main(String[] args) {
		System.out.println("============= Home Loan ==============");

		Loan l1 = new HomeLoan();
		l1.getCustomerName();
		l1.getCustomerAge();
		l1.getCustomerSalary();
		l1.getCustomerPhone();
		l1.customerCibil();
		l1.isvalidPan();
		l1.isvalidAdhar();
		
		if(l1.checkEligibility()) {
			System.out.println("Congratulations!!You are Eligible for Home Loan.");
		}else {
			System.out.println("Sorry!!");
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

		boolean eligible = true;

		if (age < 21 || age > 65) {
			System.out.println("Age must be between 21 and 65");
			return false;

		}
		if (sal < 40000) {
			System.out.println("Salary must be above 40000");
			return false;
		}
		if (cibil < 700) {
			System.out.println("cibil Score Must be above 700");
			return false;
		}
		if(pan.length() != 10) {
			System.out.println("must be 10 digit");
			return false;
			
		}
		
		if(phone != 10) {
			System.out.println("must be 10 digit");
			return false;
		}
		if(aadhaar.length() != 12) {
			System.out.println("must be 12 digit");
			return false;
		}

		return eligible;
	}

}
