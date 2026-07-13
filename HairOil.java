class HairOil{
	
	public static double getPrice(){
		return 179.00;
	}
	
	public static String getBrand(){
		return "Parachute Advansed";
	}
	
	public static String getItemVolume(){
		return "300 ML";
	}
	
	public static String getHairType(){
		return "All type";
	}

    public static String getProductBenifit(){
		return "Lengthening";
	}	
	
	public static String getMaterialTypeFree(){
		return "Formaldehyde, Paraben, Silicone and Sulphate";
	}
	
	public static void main(String hair[]){
		
		System.out.println("Features of the hair oil are:");
		
		double price = getPrice();
		System.out.println("Price of the hair oil is " + price);
		
		String brand = getBrand();
		System.out.println("Brand name of the hair oil is " + brand);
		
		String itemVolume = getItemVolume();
		System.out.println("Volume of the hair oil is " + itemVolume);
		
		String hairType = getHairType();
		System.out.println("Suitable for " + hairType + " of hair");
		
		String benifit = getProductBenifit();
		System.out.println("Benifit of this product is " + benifit);
		
		String materialTypeFree = getMaterialTypeFree();
		System.out.println("The material free from " + materialTypeFree);
	}
	
}