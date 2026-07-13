class Ecommerce{
	
	public static void main(String shopping[]){
		
		String name = "Flipkart";
		String categories[] = {"Mobiles", "Electronics", "Computer Accessories", "TVs", "Kitchen Applience", "Home Applience",
							 "Fashion", "Cosmetics", "Home Decor", "Furniture", "Toys", "Baby Care", "Stationary", "Grocery",
							 "Sports", "Auto Accessories", "Travel Accessories", "Health Care", "Body care"};
							 
		System.out.println("Name of the e-commerce website is: " + name);
		
		System.out.println("\nList of categories on the flipkart are:");
		for(String category : categories){
		    System.out.println(category);
		}
	}
}