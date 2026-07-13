class ComputerSpeakers{
	
	public static double getPrice(){
		return 399.00;
	}
	
	public static String getBrand(){
		return "ZEBRONICS";
	}
	
	public static String getColor(){
		return "Black";
	}
	
	public static String getAudioOutputMode(){
		return "Stereo";
	}
	
	public static String getItemWeight(){
		return "310 grams";
	}
	
	public static String getControllerType(){
		return "Remote control";
	}
	
	public static String getAudioDriverType(){
		return "Dynamic Driver";
	}
	
	public static void main(String sound[]){
		
		System.out.println("Features of the computer speakers are: ");
		
		double price = getPrice();
		System.out.println("Price of the computer speaker is " + price);
		
		String brand = getBrand();
		System.out.println("Brand name of the computer speaker is " + brand);
		
		String color = getColor();
		System.out.println("Color of the computer speaker is " + color);
		
		String weight = getItemWeight();
		System.out.println("Weight of the computer speaker is " + weight);
		
		String controlType = getControllerType();
		System.out.println("Control Type is " + controlType);
		
		String audioDriverType = getAudioDriverType();
		System.out.println("The audio driver type is " + audioDriverType);	
	}
}