class Earbuds{
	
	public static double getPrice(){
		return 799.00;
	}
	
	public static String getBrand(){
		return "Fire-Boltt";
	}
	
	public static String getColor(){
		return "Graphite Black";
	}
	
	public static String getModelName(){
		return "FirePods Aero Fit";
	}
	
	public static String getNoiseControl(){
		return "Adaptive Noise Cancellation and Environmental Noise Cancellation";
	}
	
	public static String getAudioDriverType(){
		return "Dynamic Driver";
	}
	
	public static String getControlType(){
		return "App";
	}
	
	public static void main(String sound[]){
		
		System.out.println("Features of the Earbuds:");
		
		double price = getPrice();
		System.out.println("Price of the earbud is " + price);
		
		String brand = getBrand();
		System.out.println("Brand of the earbud is " + brand);
		
		String color = getColor();
		System.out.println("Color of the earbud is " + color);
		
		String modelName = getModelName();
		System.out.println("The model name is " + modelName);
		
		String noiseControl = getNoiseControl();
		System.out.println("The earbud provide " + noiseControl);
		
		String audioDriverType = getAudioDriverType();
		System.out.println("The audio driver type is " + audioDriverType);
		
		String controlType = getControlType();
		System.out.println("The Earbuds are controled by an " + controlType);
	}

}