class GarbageBags{
	
	public static double getPrice(){
		return 349.00;
	}
	
	public static String getBand(){
		return "Presto";
	}
	
	public static String getColor(){
		return "Black";
	}
	
	public static String getCapacity(){
		return "25 Liters";
	}
	
	public static String getNetContentWeight(){
		return "934 Grams";
	}
	
	public static String getMaterialType(){
		return "Plastic";
	}
	
	public static String getProductUses(){
		return "Animal Waste, Biohazard Waste, Construction Waste, Food Waste, Recyclable Waste";
	}
	
	public static void main(String product[]){
		
		System.out.println("Features of the Garbage Bag:");
		
		double price = getPrice();
		System.out.println("Price of the garbage bag is " + price);
		
		String brand = getBand();
		System.out.println("Brand of the garbage bag is " + brand);
		
		String color = getColor();
		System.out.println("Color of the garbage bag is " + color);
		
		String capacity = getCapacity();
		System.out.println("Capacity of the bag is " + capacity);
		
		String netWeight = getNetContentWeight();
		System.out.println("Net content weight of the garbage bag is " + netWeight);
		
		String materialType = getMaterialType();
		System.out.println("Type of the material is " + materialType);
		
		String productUses = getProductUses();
		System.out.println("The garbage bag is uses for " + productUses);
	}
}