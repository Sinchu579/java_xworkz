class Pinterest{
	
	public static void main(String app[]){
		
		System.out.println("Login details are:");
		login("sinchu717@gmail.com", "sinchu@07", "17/07/2004");
	}
	
	public static void login(String email, String password, String dob){
		System.out.println("Email id is " + email);
		System.out.println("Password is " + password);
		System.out.println("Date of Birth is " + dob);
	}
}