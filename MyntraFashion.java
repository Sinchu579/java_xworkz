class MyntraFashion{
	
	static long mobileNo;
	static int oneTimePassword;
	static String name;
	
	public static void main(String login[]){
		
		mobileNo = 8792539952L;
		oneTimePassword = 5661;
		name = "Sinchan K N";
		
		System.out.println("The mobile  umber is " + mobileNo);
		System.out.println("The OTP is " + oneTimePassword);
		System.out.println("The name is " + name);
		
		mobileNo = 8892484045L;
		oneTimePassword = 8756;
		name = "Sanjana N";
		
		System.out.println("\nNew login details are");
		System.out.println("The mobile  umber is " + mobileNo);
		System.out.println("The OTP is " + oneTimePassword);
		System.out.println("The name is " + name);
	}
}