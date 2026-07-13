class Spotify{
	
	static String email;
	static String password;
	static String dateOfBirth;
	static String name;
	static String gender;
		
	public static void main(String login[]){
		
		email = "sinchusinchu0917@gmain.com";
		password = "sinchu@123";
		dateOfBirth = "17/07/2004";
		name = "Sinchan K N";
		gender = "Female";
		
		System.out.println("The email address is " + email);
		System.out.println("The password is " + password);
		System.out.println("Date of birth is " + dateOfBirth);
		System.out.println("The name is " + name);
		System.out.println("The gender name is " + gender);
		
		email = "sanjanan21@gmain.com";
		password = "sanju1121";
		dateOfBirth = "21/11/2002";
		name = "Sanjana N";
		gender = "Female";
		
		System.out.println("\nNew login details are");
		System.out.println("The email address is " + email);
		System.out.println("The password is " + password);
		System.out.println("Date of birth is " + dateOfBirth);
		System.out.println("The name is " + name);
		System.out.println("The gender name is " + gender);
	}
}