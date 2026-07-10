class Max{
	
	public static void main(String data[]){
		
		System.out.println("Account details are: ");
		createProfile(null, null, 8792539952L, "sahananp2126@gmail.com", "17/07/2004", "Female");
	}
	
	public static void createProfile(String firstName, String lastName, long mobileNumber, String email, String dob, String gender){
		if(firstName != null){
			System.out.println("First name is " + firstName);
		}
		else{
			System.out.println("Invalid first name");
		}
		if(lastName != null){
			System.out.println("Last name is " + lastName);
		}
		else{
			System.out.println("Invalid last name");
		}
		
		System.out.println("Mobile number is " + mobileNumber);
		System.out.println("Email id is " + email);
		System.out.println("Date of birth is " + dob);
		System.out.println("Gender is " + gender);
		
		
	}
}