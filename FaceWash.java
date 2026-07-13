class FaceWash{
	
	public static double getPrice(){
		return 273.00;
	}
	
	public static String getBrand(){
		return "Mamaearth";
	}
	
	public static String getItemVolume(){
		return "200 ML";
	}
	
	public static String getAgeRange(){
		return "Adult";
	}
	
	public static String getSkinType(){
		return "All type";
	}

    public static String getProductBenifit(){
		return "Brightening";
	}	
	
	public static void main(String face[]){
		
		System.out.println("Features of the Face wash are:");
		
		double price = getPrice();
		System.out.println("Price of the face wash is " + price);
		
		String brand = getBrand();
		System.out.println("Brand name of the face wash is " + brand);
		
		String itemVolume = getItemVolume();
		System.out.println("Volume of the face wash is " + itemVolume);
		
		String ageRange = getAgeRange();
		System.out.println("Only " + ageRange + " can use");
		
		String skinType = getSkinType();
		System.out.println("Suitable for " + skinType + " of Skin");
		
		String benifit = getProductBenifit();
		System.out.println("Benifit of this product is " + benifit);
	}
}