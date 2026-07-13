class HairGel{
	
	public static double getPrice(){
		return 168.00;
	}
	
	public static String getBrand(){
		return "Set Wet";
	}
	
	public static String getItemVolume(){
		return "250 ML";
	}
	
	public static String getAgeRange(){
		return "Adult";
	}
	
	public static String getHairType(){
		return "All type";
	}

    public static String getProductBenifit(){
		return "Shining and Smoothening";
	}	
	
	public static String getMaterialTypeFree(){
		return "Alcohol";
	}
	
	public static void main(String hair[]){
		
		System.out.println("Features of the hair gel are:");
		
		double price = getPrice();
		System.out.println("Price of the hair gel is " + price);
		
		String brand = getBrand();
		System.out.println("Brand name of the hair gel is " + brand);
		
		String itemVolume = getItemVolume();
		System.out.println("Volume of the hair gel is " + itemVolume);
		
		String ageRange = getAgeRange();
		System.out.println("Only " + ageRange + " can use");
		
		String hairType = getHairType();
		System.out.println("Suitable for " + hairType + " of hair");
		
		String benifit = getProductBenifit();
		System.out.println("Benifit of this product is " + benifit);
		
		String materialTypeFree = getMaterialTypeFree();
		System.out.println("The material free from " + materialTypeFree);
	}
}