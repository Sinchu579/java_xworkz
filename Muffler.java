class Muffler{
	
	public static double getPrice(){
		return 99.00;
	}
	
	public static String getBrand(){
		return "Fitness Mantra";
	}
	
	public static String getColor(){
		return "Multicolour";
	}
	
	public static String getItemWeight(){
		return "150 grams";
	}
	
	public static String getMaterialType(){
		return "Wool";
	}
	
	public static String getAgeRange(){
		return "Adult";
	}
	
	public static void main(String face[]){
		
		System.out.println("Features of the Muffler are:");
		
		double price = getPrice();
		System.out.println("Price of the muffler is " + price);
		
		String brand = getBrand();
		System.out.println("Brand name of the muffler is " + brand);
		
		String color = getColor();
		System.out.println("Color of the muffler is " + color);
		
		String weight = getItemWeight();
		System.out.println("Volume of the muffler is " + weight);
		
		String material = getMaterialType();
		System.out.println("Type of the material is " + material);
		
		String ageRange = getAgeRange();
		System.out.println("Suitable for " + ageRange);
	}
}