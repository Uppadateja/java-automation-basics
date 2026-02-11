package tests;

import pages.LoginPage;

public class Day6_test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		LoginPage loginpage = new LoginPage("admin", "admin123");

		loginpage.openApplication();
		
		System.out.println(loginpage.login("admin", "admin123"));
		System.out.println(loginpage.login("guest", "guest123")); 
	}

}