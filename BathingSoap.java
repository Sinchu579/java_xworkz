class BathingSoap{
	
	public static double getPrice(){
		return 182.00;
	}
	
	public static String getBrand(){
		return "Mysore Sandal";
	}
	
	public static String getItemWeight(){
		return "450 grams";
	}
	
	public static String getAgeRange(){
		return "Adult";
	}
	
	public static String getProductBenifit(){
		return "Moisturizing, Nourishing";
	}
	
	public static String getSpecialFeature(){
		return "Nourishing, Scented, Moisturizing";
	}
	
	public static String getActiveIngredient(){
		return "Sandalwood Oil";
	}
	
	public static void main(String soap[]){
		
		System.out.println("Features of Mysore Sandal Bathing Soap:");
		
		double price = getPrice();
		System.out.println("Proce of the Soap is " + price);
		
		String brand = getBrand();
		System.out.println("Brand of the soap is " + brand);
		
		String weight = getItemWeight();
		System.out.println("Weight of the soap is " + weight);
		
		String ageRange = getAgeRange();
		System.out.println("only " + ageRange + " can use");
		
		String benifit = getProductBenifit();
		System.out.println("Benifits of this product are " + benifit);
		
		String feature = getSpecialFeature();
		System.out.println("Special features of this product are " + feature);
		
		String ingredient = getActiveIngredient();
		System.out.println("Active ingredient of this product is " + ingredient);
	}
}