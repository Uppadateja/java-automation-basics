package tests;

import pages.LoginPage;

public class Day4_test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		LoginPage adminlogin = new LoginPage("admin", "admin123");


		LoginPage guestlogin = new LoginPage("guest", "guest123");
		
		
		System.out.println(adminlogin.login("admin", "admin123"));
		System.out.println(guestlogin.login("guest", "guerst123")); 
	}

}