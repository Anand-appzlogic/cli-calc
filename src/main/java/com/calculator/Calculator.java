package com.calculator;

import java.util.Scanner;

public class Calculator {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Welcome :::: CLI Calculator");
		while (true) {

			System.out.println("Enter first number::");
			double number1 = sc.nextDouble();

			System.out.println("Enter second number::");
			double number2 = sc.nextDouble();

			System.out.println("Enter operator::");
			char operator = sc.next().charAt(0);

			double result = 0;

			switch (operator) {
			case '+':
				result = number1 + number2;
				break;
			case '-':
				result = number1 - number2;
				break;

			case '*':
				result = number1 * number2;
				break;

			case '/':
				if (number2 == 0) {
					System.out.println("division by zero : not possible");
					continue;

				}
				result = number1 / number2;
				break;

			default:
				System.out.println("operator not found(invalid)");
				continue;

			}
			System.out.println("Result " + " " + result);

			System.out.println("Do you want to continue?");
			String choice = sc.next();

			if (!choice.equalsIgnoreCase("yes")) {
				break;
			}

		}
		System.out.println("Thank-you");
		sc.close();

	}

}
