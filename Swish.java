class Swish{
	
	public static int search(String foodName){
		
		int price = 0;
		
		if(foodName == "Rajma Chawal"){
			price = 140;
		}
		
		else if(foodName == "Kadhi Rice"){
			price = 130;
		}
		
		else if(foodName == "Punjabi Aloo Samosa"){
			price = 80;
		}
		
		else if(foodName == "Peri Peri Samosa"){
			price = 95;
		}
		
		else if(foodName == "Cheese Corn Kurkure Momos"){
			price = 120;
		}
		
		else if(foodName == "Veg Momos"){
			price = 99;
		}
		
		else if(foodName == "Chicken Poppers"){
			price = 140;
		}
		
		else if(foodName == "Chilli Cheese Potato Shots"){
			price = 110;
		}
		
		else if(foodName == "Peri Peri Button Idli"){
			price = 90;
		}
		
		else if(foodName == "Podi Idli"){
			price = 85;
		}
		
		else if(foodName == "Kachori Chole Chaat"){
			price = 95;
		}
		
		else if(foodName == "Dahi Samosa Chaat"){
			price = 105;
		}
		
		else if(foodName == "Bread Pakora"){
			price = 70;
		}
		
		else if(foodName == "Vada Sambhare"){
			price = 85;
		}
		
		else if(foodName == "Grilled Paneer Wrap"){
			price = 120;
		}
		
		else if(foodName == "Veg Noodles"){
			price = 109;
		}
		
		else if(foodName == "Paneer Tikka Roll"){
			price = 130;
		}
		
		else if(foodName == "Chocolate Oreo Shake"){
			price = 140;
		}
		
		else if(foodName == "Chocolate Lava Cake"){
			price = 110;
		}
		
		else if(foodName == "Nutella Bun Muska"){
			price = 85;
		}
		
		else if(foodName == "Vanilla Ice Cream"){
			price = 60;
		}
		
		else if(foodName == "Brownie with Ice Cream"){
			price = 140;
		}
		
		else if(foodName == "Aloo Paratha"){
			price = 99;
		}
		
		else if(foodName == "Paneer Paratha"){
			price = 119;
		}
		
		else if(foodName == "Masala Toast Sandwich"){
			price = 90;
		}
		
		else if(foodName == "Cheese Garlic Bread"){
			price = 110;
		}
		
		else if(foodName == "Vegetable Maggi"){
			price = 75;
		}
		
		else if(foodName == "Peri Peri Cheese Maggi"){
			price = 95;
		}
		
		else if(foodName == "Caesar Salad"){
			price = 149;
		}
		
		else if(foodName == "Chocolate Pastry"){
			price = 129;
		}
		
		return price;
		
	}
	
	public static int search(String foodName, int quantity){
		
		int price = 0;
		
		if(foodName == "Rajma Chawal"){
			price = 140 * quantity;
		}
		
		else if(foodName == "Kadhi Rice"){
			price = 130 * quantity;
		}
		
		else if(foodName == "Punjabi Aloo Samosa"){
			price = 80 * quantity;
		}
		
		else if(foodName == "Peri Peri Samosa"){
			price = 95 * quantity;
		}
		
		else if(foodName == "Cheese Corn Kurkure Momos"){
			price = 120 * quantity;
		}
		
		else if(foodName == "Veg Momos"){
			price = 99 * quantity;
		}
		
		else if(foodName == "Chicken Poppers"){
			price = 140 * quantity;
		}
		
		else if(foodName == "Chilli Cheese Potato Shots"){
			price = 110 * quantity;
		}
		
		else if(foodName == "Peri Peri Button Idli"){
			price = 90 * quantity;
		}
		
		else if(foodName == "Podi Idli"){
			price = 85 * quantity;
		}
		
		else if(foodName == "Kachori Chole Chaat"){
			price = 95 * quantity;
		}
		
		else if(foodName == "Dahi Samosa Chaat"){
			price = 105 * quantity;
		}
		
		else if(foodName == "Bread Pakora"){
			price = 70 * quantity;
		}
		
		else if(foodName == "Vada Sambhare"){
			price = 85 * quantity;
		}
		
		else if(foodName == "Grilled Paneer Wrap"){
			price = 120 * quantity;
		}
		
		else if(foodName == "Veg Noodles"){
			price = 109 * quantity;
		}
		
		else if(foodName == "Paneer Tikka Roll"){
			price = 130 * quantity;
		}
		
		else if(foodName == "Chocolate Oreo Shake"){
			price = 140 * quantity;
		}
		
		else if(foodName == "Chocolate Lava Cake"){
			price = 110 * quantity;
		}
		
		else if(foodName == "Nutella Bun Muska"){
			price = 85 * quantity;
		}
		
		else if(foodName == "Vanilla Ice Cream"){
			price = 60 * quantity;
		}
		
		else if(foodName == "Brownie with Ice Cream"){
			price = 140 * quantity;
		}
		
		else if(foodName == "Aloo Paratha"){
			price = 99 * quantity;
		}
		
		else if(foodName == "Paneer Paratha"){
			price = 119 * quantity;
		}
		
		else if(foodName == "Masala Toast Sandwich"){
			price = 90 * quantity;
		}
		
		else if(foodName == "Cheese Garlic Bread"){
			price = 110 * quantity;
		}
		
		else if(foodName == "Vegetable Maggi"){
			price = 75 * quantity;
		}
		
		else if(foodName == "Peri Peri Cheese Maggi"){
			price = 95 * quantity;
		}
		
		else if(foodName == "Caesar Salad"){
			price = 149 * quantity;
		}
		
		else if(foodName == "Chocolate Pastry"){
			price = 129 * quantity;
		}
		
		return price;	
	}
	
	public static void main(String food[]){
			
		String foodName = "Veg Momos";
		int price = search(foodName);
			
		System.out.println("The price of the " + foodName + " is " + price);
			
		int quantity = 2;
		int priceWithQuantity = search(foodName, quantity);
			
		System.out.println("The price for " + quantity + " " + foodName + " is " + priceWithQuantity);
		
		foodName = "Chocolate Pastry";
		price = search(foodName);
			
		System.out.println("\nThe price of the " + foodName + " is " + price);
		
		quantity = 2;
		priceWithQuantity = search(foodName, quantity);
			
		System.out.println("The price for " + quantity + " " + foodName + " is " + priceWithQuantity);
		
		foodName = "Veg Noodles";
		price = search(foodName);
			
		System.out.println("\nThe price of the " + foodName + " is " + price);
		
		quantity = 3;
		priceWithQuantity = search(foodName, quantity);
			
		System.out.println("The price for " + quantity + " " + foodName + " is " + priceWithQuantity);
	}
}