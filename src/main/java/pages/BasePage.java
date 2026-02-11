package pages;

public class BasePage {

	protected String baseurl;
	
	public BasePage() {
		this.baseurl = "https://example.com";
	}
	
	public void openApplication() {
		System.out.println("Opening app with: "+ baseurl);
	}
}
