class Instagram{
	
	public static  void main(String app[]){
		System.out.println("main started");
		System.out.println("Login details are:");
		login("Sinchana K N", "sinchu717@gmail.com", "Sinchu@017", 8796345352L, "17/07/2004", "sinch_u1417");
		
		System.out.println("main ended");
	}
	
	public static void login(String name, String email, String password, long mobileNumber, String dob, String userName){
		System.out.println(name);
		System.out.println(email);
		System.out.println(password);
		System.out.println(mobileNumber);
		System.out.println(dob);
		System.out.println(userName);
	}
}