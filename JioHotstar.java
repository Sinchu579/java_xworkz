class JioHotstar{
	
	public static void main(String app[]){
		
		System.out.println("Login details are:");
		login(8796345352L, 5678);
	}
	
	public static void login(long mobileNo, int otp){
		System.out.println("Mobile Number is " + mobileNo);
		System.out.println("One time password is " + otp);
	}
}