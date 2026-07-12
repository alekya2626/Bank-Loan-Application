package com.loanapplication;

import java.util.Scanner;

public class PersonalLoan implements Loan {

    static Scanner sc = new Scanner(System.in);

    String name;
    int age;
    double salary;
    String phone;
    String pan;
    String aadhaar;
    int cibil;

    public static void main(String[] args) {

        System.out.println("========== PERSONAL LOAN ==========\n");

        Loan l1 = new PersonalLoan();

        l1.getCustomerName();
        l1.getCustomerAge();
        l1.getCustomerSalary();
        l1.getCustomerPhone();
        l1.isvalidPan();
        l1.isvalidAdhar();
        l1.customerCibil();

        if (l1.checkEligibility()) {
            System.out.println("\n Congratulations! You are Eligible for Personal Loan.");
        } else {
            System.out.println("\n Sorry! You are NOT Eligible for Personal Loan.");
        }

    }

    @Override
    public void getCustomerName() {

        System.out.print("Enter Customer Name : ");
        name = sc.nextLine();

    }

    @Override
    public void getCustomerAge() {

        System.out.print("Enter Age : ");
        age = sc.nextInt();

    }

    @Override
    public void getCustomerSalary() {

        System.out.print("Enter Monthly Salary : ");
        salary = sc.nextDouble();

    }

    @Override
    public void getCustomerPhone() {

        sc.nextLine();

        System.out.print("Enter Mobile Number : ");
        phone = sc.nextLine();

    }

    @Override
    public void isvalidPan() {

        System.out.print("Enter PAN Number : ");
        pan = sc.nextLine();

    }

    @Override
    public void isvalidAdhar() {

        System.out.print("Enter Aadhaar Number : ");
        aadhaar = sc.nextLine();

    }

    @Override
    public void customerCibil() {

        System.out.print("Enter CIBIL Score : ");
        cibil = sc.nextInt();

    }

    @Override
    public boolean checkEligibility() {

        boolean eligible = true;

        if (age < 21 || age > 60) {
            System.out.println(" Age should be between 21 and 60 years.");
            eligible = false;
        }

        if (salary < 25000) {
            System.out.println(" Monthly Salary should be at least ₹25,000.");
            eligible = false;
        }

        if (cibil < 750) {
            System.out.println(" CIBIL Score should be at least 750.");
            eligible = false;
        }

        if (phone.length() != 10) {
            System.out.println(" Invalid Mobile Number.");
            eligible = false;
        }

        if (pan.length() != 10) {
            System.out.println(" Invalid PAN Number.");
            eligible = false;
        }

        if (aadhaar.length() != 12) {
            System.out.println(" Invalid Aadhaar Number.");
            eligible = false;
        }

        return eligible;
    }
}