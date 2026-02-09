package pages;

public class LoginPage {

	String validUsername;
	String validPassword;
	
	//Constructor
	public LoginPage(String username, String password) {
		this.validUsername= username;
		this.validPassword= password;
	}
	
	public boolean login(String username, String password) {
		if(this.validUsername.equals(username)&& this.validPassword.equals(password)) {
			return true;
		}
		else {
			return false;
		}
	}
	
	
}
