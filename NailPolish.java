class NailPolish{
	
	public static double getPrice(){
		return 85.00;
	}
	
	public static String getBrand(){
		return "LAKME";
	}
	
	public static String getColor(){
		return "Red";
	}
	
	public static String getLiquidVolume(){
		return "6 ML";
	}
	
	public static String getSpecialFeature(){
		return "Chip Resistant";
	}
	
	public static String getProductBenefit(){
		return "Long lasting and chip resistant";
	}
	
	public static void main(String nail[]){
		
		System.out.println("Features of the nail polish are: ");
		
		double price = getPrice();
		System.out.println("Price of the nail polish is " + price);
		
		String brand = getBrand();
		System.out.println("Brand name of the nail polish is " + brand);
		
		String color = getColor();
		System.out.println("Color of the nail polish is " + color);
		
		String liquidVolume = getLiquidVolume();
		System.out.println("Volume of the nail polish is " + liquidVolume);
		
		String specialFeature = getSpecialFeature();
		System.out.println("Special feature is " + specialFeature);
		
		String benifit = getProductBenefit();
		System.out.println("Benifits of product are " + benifit);
	}
}