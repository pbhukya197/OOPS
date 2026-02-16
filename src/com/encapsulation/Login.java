package com.encapsulation;

public class Login {

	public String username;
	private String password;
	
	Login(String username,String password){
		this.username = username;
		this.password = password;
	}
	
	public boolean checkPassword(String input) {
		return password.equals(input);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Login user = new Login("praveen","mypassword");
		System.out.println("Username: " + user.username);

        if (user.checkPassword("mypassword")) {
            System.out.println("Login successful ✅");
        } else {
            System.out.println("Wrong password ❌");
        }

	}

}
