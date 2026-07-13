class BodyLotion{
	
	public static double getPrice(){
		return 519.00;
	}
	
	public static String getBrand(){
		return "Jergens";
	}
	
	public static String getItemVolume(){
		return "400 ML";
	}
	
	public static String getSkinType(){
		return "Dry";
	}
	
	public static String getAgeRange(){
		return "Adult";
	}
	
	public static String getProductBenefit(){
		return "Softening, Moisturizing";
	}
	
	public static String getItemWeight(){
		return "450 grams";
	}
	
	public static String getSpecialFeature(){
		return "Non Drying";
	}
	
	public static void main(String lotion[]){
		
		System.out.println("Features of the Body Lotion are:");
		
		double price = getPrice();
		System.out.println("Price of the lotion is " + price);
		
		String brand = getBrand();
		System.out.println("Brand name of the lotion is " + brand);
		
		String itemVolume = getItemVolume();
		System.out.println("Volume of the body lotion is " + itemVolume);
		
		String skinType = getSkinType();
		System.out.println("This lotion is suitable for " + skinType + " skin");
		
		String ageRange = getAgeRange();
		System.out.println("Only " + ageRange + " can Apply");
		
		String benifit = getProductBenefit();
		System.out.println("Benifits of product are " + benifit);
		
		String weight = getItemWeight();
		System.out.println("Weight of the lotion is " + weight);
		
		String specialFeature = getSpecialFeature();
		System.out.println("Special feature is " + specialFeature);
	}
}