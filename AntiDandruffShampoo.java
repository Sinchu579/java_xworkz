class AntiDandruffShampoo{
	
	public static double getPrice(){
		return 573.00;
	}
	
	public static String getBrand(){
		return "Head & Shoulders";
	}
	
	public static String getHairType(){
		return "All type";
	}
	
	public static String getItemForm(){
		return "Liquid";
	}
	
	public static String getSpecialFeature(){
		return "Dermatologist Tested";
	}
	
	public static String getProductBenefit(){
		return "Anti-Dandruff, Cleansing, Detoxifying";
	}
	
	public static String getLiquidVolume(){
		return "1000 ML";
	}
	
	public static String getItemWeight(){
		return "1036 Grams";
	}
	
	public static String getAgeRange(){
		return "Adult";
	}
	
	public static void main(String product[]){
		
		System.out.println("Features of Anti-Dandruff Shampoo:");
		
		double price = getPrice();
		System.out.println("Price of the shampoo is " + price);
		
		String brand = getBrand();
		System.out.println("Brand of the shampoo is " + brand);
		
		String hairType = getHairType();
		System.out.println("Apply for " + hairType + " of hair");
		
		String itemForm = getItemForm();
		System.out.println("Shampoo formed in " + itemForm + " form");
		
		String specialFeature = getSpecialFeature();
		System.out.println("Special feature of the shampoo is " + specialFeature);
		
		String productBenifit = getProductBenefit();
		System.out.println("Benifits of this shampoo are " + productBenifit);
		
		String liquidVolume = getLiquidVolume();
		System.out.println("Volume or Size of the shampoo is " + liquidVolume);
		
		String itemWeight = getItemWeight();
		System.out.println("Weight of the shampoo is " + itemWeight);
		
		String age = getAgeRange();
		System.out.println("Only " + age + " can use");
	}
}
