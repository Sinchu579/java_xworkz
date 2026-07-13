class NailCutter{
	
	public static double getPrice(){
		return 140.00;
	}
	
	public static String getBrand(){
		return "VEGA";
	}
	
	public static String getColor(){
		return "Silver";
	}
	
	public static String getItemWeight(){
		return "50 grams";
	}
	
	public static String getBladeMaterial(){
		return "Stainless Steel";
	}
	
	public static void main(String nail[]){
		
		System.out.println("Features of the nail cutter are: ");
		
		double price = getPrice();
		System.out.println("Price of the nail cutter is " + price);
		
		String brand = getBrand();
		System.out.println("Brand name of the nail cutter is " + brand);
		
		String color = getColor();
		System.out.println("Color of the nail cutter is " + color);
		
		String weight = getItemWeight();
		System.out.println("Weight of the nail polish is " + weight);
		
		String bladeMaterial = getBladeMaterial();
		System.out.println("Type of the blade is " + bladeMaterial);
		
	}
}