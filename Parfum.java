class Parfum{
	
	public static double getPrice(){
		return 299.00;
	}
	
	public static String getBrand(){
		return "Arabian Aroma";
	}
	
	public static String getItemVolume(){
		return "50 ML";
	}
	
	public static String getModelName(){
		return "Arabian Aroma Old Money";
	}
	
	public static String getAgeRange(){
		return "Adult";
	}
	
	public static void main(String scent[]){
		
		System.out.println("Features of the Parfum are:");
		
		double price = getPrice();
		System.out.println("Price of the parfum is " + price);
		
		String brand = getBrand();
		System.out.println("Brand of the parfum is " + brand);
		
		String itemVolume = getItemVolume();
		System.out.println("Volume of the parfum is " + itemVolume);
		
		String modelName = getModelName();
		System.out.println("The model name is " + modelName);
		
		String ageRange = getAgeRange();
		System.out.println("Only " + ageRange + " can use");
	}
	
}