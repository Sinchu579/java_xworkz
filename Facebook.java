class Facebook{
	
	public static  void main(String app[]){
		
		System.out.println("Login details are:");
		login("Sinchana", "K N", "17/07/2004", "Female", "sinchu717@gmail.com", 8796345352L, "Sinchu@017");
		
	}
	
	public static void login(String firstName, String surName, String dob, String gender, String email, long mobileNumber, String password){
		System.out.println("First name is " + firstName);
		System.out.println("Sur name is " + surName);
		System.out.println("Date of Birth is " + dob);
		System.out.println("Gender is " + gender);
		System.out.println("Email id is " + email);
		System.out.println("Mobile number is " + mobileNumber);
		System.out.println("Password is " + password);
		
	}
}