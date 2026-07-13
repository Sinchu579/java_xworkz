class FaceCream{
	
	public static double getPrice(){
		return 632.00;
	}
	
	public static String getBrand(){
		return "Lotus Herbals";
	}
	
	public static String getItemVolume(){
		return "50 ML";
	}
	
	public static String getAgeRange(){
		return "Adult";
	}
	
	public static String getSkinType(){
		return "All type";
	} 
	
	public static String getActiveIngredient(){
		return "Green Tea Extract";
	}
	
	public static String getProductBenifit(){
		return "Anti-Aging";
	}
	
	public static void main(String cream[]){
		
		System.out.println("Features of the Face cream are:");
		
		double price = getPrice();
		System.out.println("Price of the face cream is " + price);
		
		String brand = getBrand();
		System.out.println("Brand name of the face cream is " + brand);
		
		String itemVolume = getItemVolume();
		System.out.println("Volume of the face cream is " + itemVolume);
		
		String ageRange = getAgeRange();
		System.out.println("Only " + ageRange + " can use");
		
		String skinType = getSkinType();
		System.out.println("Suitable for " + skinType + " of Skin");
		
		String ingredient = getActiveIngredient();
		System.out.println("Active ingredient of this product is " + ingredient);
		
		String benifit = getProductBenifit();
		System.out.println("Benifit of this product is " + benifit);
	}
}