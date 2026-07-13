class LinkedIn{
	
	public static void main(String app[]){
		
		System.out.println("Login details are:");
		login("sinchu717@gmail.com", 8796345352L, "Sinchu@717");
	}
	
	public static void login(String email, long mobileNo, String password){
		System.out.println("Email id is " + email);
		System.out.println("Mobile Number is " + mobileNo);
		System.out.println("Password is " + password);
	}
}