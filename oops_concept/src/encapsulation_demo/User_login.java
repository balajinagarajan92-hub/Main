package encapsulation_demo;

public class User_login {
	
	private String userName;
    private String password;
   
    public void setDetails(String userName, String password) 
    {
        this.userName = userName;
        this.password = password;
    }
    
    public String getUserName() 
    {
        return userName;
    }
    public String getPswd()
    {
        return password;
    }

    public void setPassword(String newPassword)
    {
        password = newPassword;
        System.out.println("Password updated Successfully!");
    }
    
    public boolean login(String uName, String pswd)
    {
        if (userName.equals(uName) && password.equals(pswd))
        {
            return true;
        } else 
        {
            return false;
        }
    }

	public static void main(String[] args)
	{
	// Step 1: Create object
    User_login ul = new User_login();

    // Step 2: Set user details using method
    ul.setDetails("Love", "000143");

    // Step 3: Display details
    System.out.println("Username: " + ul.getUserName());
    System.out.println("Password: " + ul.getPswd());

    // Step 4: Update password
    ul.setPassword("Madhu@143");

    // Step 5: Display updated password
    System.out.println("Updated Password: " + ul.getPswd());

    // Step 6: Login check
    if (ul.login("Love", "Madhu@144")) {
        System.out.println("Login Successful!");
    } else {
        System.out.println("Login Failed!");
    }
}
}

