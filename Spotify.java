class Spotify{
	
		public static  void main(String app[]){
		
		System.out.println("Login details are:");
		login("Sinchana K N", "17/07/2004", "Female", "sinchu717@gmail.com", "Sinchu@017");
		
	}
	
	public static void login(String name, String dob, String gender, String email, String password){
		System.out.println("Name is " + name);
		System.out.println("Date of Birth is " + dob);
		System.out.println("Gender is " + gender);
		System.out.println("Email id is " + email);
		System.out.println("Password is " + password);
		
	}
}