class Helmet{
	
	public static double getPrice(){
		return 1599.00;
	}
	
	public static String getBrand(){
		return "TVS";
	}
	
	public static String getColor(){
		return "Rouge";
	}
	
	public static String getItemWeight(){
		return "850 grams";
	}
	
	public static String getMaterialType(){
		return "Polycarbonate";
	}
	
	public static String getClosureType(){
		return "Ratchet mechanism";
	}
	
	public static void main(String face[]){
		
		System.out.println("Features of the Helmet are:");
		
		double price = getPrice();
		System.out.println("Price of the helmet is " + price);
		
		String brand = getBrand();
		System.out.println("Brand name of the helmet is " + brand);
		
		String color = getColor();
		System.out.println("Color of the helmet is " + color);
		
		String weight = getItemWeight();
		System.out.println("Volume of the gloves is " + weight);
		
		String material = getMaterialType();
		System.out.println("Type of the material is " + material);
		
		String closureType = getClosureType();
		System.out.println("The closure type is " + closureType);
	}
		
}