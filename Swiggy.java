class Swiggy{
	
	public static double search(String item){
		
		System.out.println("search started");
		double price = 0.0;
		
		if(item == "Burger"){
			price = 99;
		}
		else if(item == "Pizza"){
			price = 129;
		}
		else if(item == "Veg Biryani"){
			price = 224;
		}
		else if(item == "Paneer Sandwich"){
			price = 55;
		}
		else if(item == "Chicken Kabab"){
			price = 155;
		}
		
		System.out.println("search ended");
		return price;
		
	}
	
	public static void main(String food[]){
		
		System.out.println("main started");
		
		String itemName = "Chicken Kabab";
		double price = search(itemName);
		
		System.out.println("Price of the " + itemName + " is " + price);
		
		System.out.println("main ended");
	}
}