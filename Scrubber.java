class Scrubber{
	
	public static double getPrice(){
		return 185.00;
	}
	
	public static String getBrand(){
		return "Scotch-Brite";
	}
	
	public static String getColor(){
		return "Multicolour";
	}
	
	public static String getMaterialType(){
		return "Sponge";
	}
	
	public static String getItemWeight(){
		return "50 grams";
	}
	
	public static void main(String scrub[]){
		
		System.out.println("Features of the scrubber are:");
		
		double price = getPrice();
		System.out.println("Price of the scrubber is " + price);
		
		String brand = getBrand();
		System.out.println("Brand name of the scrubber is " + brand);
		
		String color = getColor();
		System.out.println("color of the scrubber is in " + color);
		
		String materialType = getMaterialType();
		System.out.println("The type of the material is " + materialType);
		
		String weight = getItemWeight();
		System.out.println("Weight of the scrubber is " + weight); 
	}
}