package com.pack2.UserReg52;

import java.util.Scanner;

public class Run {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		while (true) 
		{
			System.out.println("Welcome");
			System.out.println("Enter your choice"
								+ "\n1.Register"
								+ "\n2.Login"
								+ "\n3.exit");
			int key = Integer.parseInt(sc.nextLine());
			switch (key) {
			case 1:
				RegisterUser.register();
				break;
			case 2:
				Login.login();
				break;
			case 3:
				System.out.println("Thank you...");
				return;

			default:
				break;
			}
		}
	}

}
