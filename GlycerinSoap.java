class GlycerinSoap{
	
	public static double getPrice(){
		return 457.00;
	}
	
	public static String getBrand(){
		return "Pears";
	}
	
	public static String getSkinType(){
		return "All type";
	} 
	
	public static String getProductBenefit(){
		return "Cleansing";
	}
	
	public static String getAdditionalFeature(){
		return "balance ph level";
	}
	
	public static String getSpecialIngredient(){
		return "Glycerin";
	}
	
	public static String getProductWeight(){
		return "1000 grams";
	}
	
	public static String getMaterialTypeFree(){
		return "Paraben";
	}
	
	public static void main(String product[]){
		
		System.out.println("Features of the Glycerin Soap:");
		
		double price = getPrice();
		System.out.println("Price oof the soap is " + price);
		
		String brand = getBrand();
		System.out.println("Brand of the soap is " + brand);
		
		String skinType = getSkinType();
		System.out.println("Apply for " + skinType + " of Skin");
		
		String productBenifit = getProductBenefit();
		System.out.println("Benifit of this soap is " + productBenifit);
		
		String additionalFeature = getAdditionalFeature();
		System.out.println("Additional feature of this soap is " + additionalFeature);
		
		String ingredient = getSpecialIngredient();
		System.out.println(ingredient + " is a special ingredient of the soap");
		
		String weight = getProductWeight();
		System.out.println("Weigth of the soap is " + weight);
		
		String typeFree = getMaterialTypeFree();
		System.out.println("The materual of the soap is free from " + typeFree);
		
	}
}