package pages;

public class LoginPage extends BasePage {

	private String validUsername;
	private String validPassword;
	
	//Constructor
	public LoginPage(String username, String password) {
		super(); // Calls BasePage constructor
		this.validUsername= username;
		this.validPassword= password;
	}
	
	public boolean login(String username, String password) {
		System.out.println(baseurl); // verified for protected baseurl
		if(this.validUsername.equals(username)&& this.validPassword.equals(password)) {
			return true;
		}
		else {
			return false;
		}
	}
	
	
}
