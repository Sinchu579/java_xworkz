class NailPolishRemover{
	
	public static double getPrice(){
		return 49.00;
	}
	
	public static String getBrand(){
		return "INSIGHT";
	}
	
	public static String getScent(){
		return "Strawberry";
	}
	
	public static String getItemWeight(){
		return "31 grams";
	}
	
	public static String getItemForm(){
		return "Wipe";
	}
	
	public static String getMaterialFeature(){
		return "Vitamin E Enriched";
	}
	
	public static void main(String nail[]){
		
		System.out.println("Features of the nail polish remover are: ");
		
		double price = getPrice();
		System.out.println("Price of the nail polish remover is " + price);
		
		String brand = getBrand();
		System.out.println("Brand name of the nail polish remover is " + brand);
		
		String scent = getScent();
		System.out.println("The nail polish remover is in " + scent + " flavour");
		
		String weight = getItemWeight();
		System.out.println("Weight of the nail polish remover is " + weight);
		
		String itemForm = getItemForm();
		System.out.println("The nail polish remover available in " + itemForm + " form");
		
		String material = getMaterialFeature();
		System.out.println("The nail polish remover is " + material);
	}
}