class DishWashingGloves{
	
	public static double getPrice(){
		return 268.00;
	}
	
	public static String getBrand(){
		return "GLUN";
	}
	
	public static String getColor(){
		return "Pink";
	}
	
	public static String getMatetialType(){
		return "Silicone";
	}
	
	public static String getSpecialFeature(){
		return "Heat Resistant";
	}
	
	public static String getItemWeight(){
		return "230 grams";
	}
	
	public static String getAgeRange(){
		return "Adult";
	}
	
	public static void main(String face[]){
		
		System.out.println("Features of the dish washing gloves are:");
		
		double price = getPrice();
		System.out.println("Price of the gloves is " + price);
		
		String brand = getBrand();
		System.out.println("Brand name of the gloves is " + brand);
		
		String color = getColor();
		System.out.println("Color of the gloves is " + color);
		
		String material = getMatetialType();
		System.out.println("Type of the material is " + material);
		
		String feature = getSpecialFeature();
		System.out.println("Special feature of this product is " + feature);
		
		String weight = getItemWeight();
		System.out.println("Volume of the gloves is " + weight);
		
		String ageRange = getAgeRange();
		System.out.println("Only " + ageRange + " can use");

	}
}