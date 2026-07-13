class Instagram{
	
	public static  void main(String app[]){
		
		System.out.println("Login details are:");
		login("Sinchana K N", "sinchu717@gmail.com", "Sinchu@017", 8796345352L, "17/07/2004", "sinch_u1417");
		
	}
	
	public static void login(String name, String email, String password, long mobileNumber, String dob, String userName){
		System.out.println("Name is " + name);
		System.out.println("Email id is " + email);
		System.out.println("Password is " + password);
		System.out.println("Mobile number is " + mobileNumber);
		System.out.println("Date of Birth is " + dob);
		System.out.println("User name is " + userName);
	}
}