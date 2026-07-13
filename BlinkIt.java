class BlinkIt{
	
	public static int search(String itemName){
		
		int price = 0;
		
		if(itemName == "Cola Soda"){
			price = 39;
		}
		
		else if(itemName == "Lime Soda"){
			price = 38;
		}
		
		else if(itemName == "Coffee Milkshake"){
			price = 51;
		}
		
		else if(itemName == "Lemon Iced Tea"){
			price = 133;
		}
		
		else if(itemName == "Spicy Cola Soda"){
			price = 39;
		}
		
		else if(itemName == "Diet Cola"){
			price = 50;
		}
		
		else if(itemName == "Cumin Masala Soda"){
			price = 230;
		}
		
		else if(itemName == "Butter Popcorn"){
			price = 25;
		}
		
		else if(itemName == "Chocolate Popcorn"){
			price = 506;
		}
		
		else if(itemName == "Banana Chips"){
			price = 72;
		}
		
		else if(itemName == "Spicy Triangles Chips"){
			price = 20;
		}
		
		else if(itemName == "Cheese Potato Chips"){
			price = 148;
		}
		
		else if(itemName == "Spicy Snack Sticks"){
			price = 31;
		}
		
		else if(itemName == "Sweet Chili Nachos"){
			price = 152;
		}
		
		else if(itemName == "Spicy Cheese Puffs"){
			price = 77;
		}
		
		else if(itemName == "Basil Potato Chips"){
			price = 51;
		}
		
		else if(itemName == "Spicy Gram Flour Noodles"){
			price = 60;
		}
		
		else if(itemName == "Potato Noodles Snack"){
			price = 55;
		}
		
		else if(itemName == "Fried Moong Lentils"){
			price = 60;
		}
		
		else if(itemName == "Rice and Kidney Bean Curry"){
			price = 150;
		}
		
		else if(itemName == "French Fries"){
			price = 117;
		}
		
		else if(itemName == "Veggie Burger Patties"){
			price = 136;
		}
		
		else if(itemName == "Spiced Potato Patties"){
			price = 124;
		}
		
		else if(itemName == "Potato Smiley Faces"){
			price = 156;
		}
		
		else if(itemName == "Veggie and Cheese Dumplings"){
			price = 283;
		}
		
		else if(itemName == "Veggie Spring Rolls"){
			price = 176;
		}
		
		else if(itemName == "Layered Flatbread"){
			price = 113;
		}
		
		else if(itemName == "Burger Buns"){
			price = 40;
		}
		
		else if(itemName == "Brown Rice Cakes"){
			price = 139;
		}
		
		else if(itemName == "Sweet Fruit Bun"){
			price = 20;
		}
		
		return price;	
	}
	
	public static int search(String itemName, int quantity){
		
		int price = 0;
		
		if(itemName == "Cola Soda"){
			price = 39 * quantity;
		}
		
		else if(itemName == "Lime Soda"){
			price = 38 * quantity;
		}
		
		else if(itemName == "Coffee Milkshake"){
			price = 51 * quantity;
		}
		
		else if(itemName == "Lemon Iced Tea"){
			price = 133 * quantity;
		}
		
		else if(itemName == "Spicy Cola Soda"){
			price = 39 * quantity;
		}
		
		else if(itemName == "Diet Cola"){
			price = 50 * quantity;
		}
		
		else if(itemName == "Cumin Masala Soda"){
			price = 230 * quantity;
		}
		
		else if(itemName == "Butter Popcorn"){
			price = 25 * quantity;
		}
		
		else if(itemName == "Chocolate Popcorn"){
			price = 506 * quantity;
		}
		
		else if(itemName == "Banana Chips"){
			price = 72 * quantity;
		}
		
		else if(itemName == "Spicy Triangles Chips"){
			price = 20 * quantity;
		}
		
		else if(itemName == "Cheese Potato Chips"){
			price = 148 * quantity;
		}
		
		else if(itemName == "Spicy Snack Sticks"){
			price = 31 * quantity;
		}
		
		else if(itemName == "Sweet Chili Nachos"){
			price = 152 * quantity;
		}
		
		else if(itemName == "Spicy Cheese Puffs"){
			price = 77 * quantity;
		}
		
		else if(itemName == "Basil Potato Chips"){
			price = 51 * quantity;
		}
		
		else if(itemName == "Spicy Gram Flour Noodles"){
			price = 60 * quantity;
		}
		
		else if(itemName == "Potato Noodles Snack"){
			price = 55 * quantity;
		}
		
		else if(itemName == "Fried Moong Lentils"){
			price = 60 * quantity;
		}
		
		else if(itemName == "Rice and Kidney Bean Curry"){
			price = 150 * quantity;
		}
		
		else if(itemName == "French Fries"){
			price = 117 * quantity;
		}
		
		else if(itemName == "Veggie Burger Patties"){
			price = 136 * quantity;
		}
		
		else if(itemName == "Spiced Potato Patties"){
			price = 124 * quantity;
		}
		
		else if(itemName == "Potato Smiley Faces"){
			price = 156 * quantity;
		}
		
		else if(itemName == "Veggie and Cheese Dumplings"){
			price = 283 * quantity;
		}
		
		else if(itemName == "Veggie Spring Rolls"){
			price = 176 * quantity;
		}
		
		else if(itemName == "Layered Flatbread"){
			price = 113 * quantity;
		}
		
		else if(itemName == "Burger Buns"){
			price = 40 * quantity;
		}
		
		else if(itemName == "Brown Rice Cakes"){
			price = 139 * quantity;
		}
		
		else if(itemName == "Sweet Fruit Bun"){
			price = 20 * quantity;
		}
		
		return price;	
	}
	
	public static void main(String food[]){
			
		String itemName = "Lime Soda";
		int price = search(itemName);
			
		System.out.println("The price of the " + itemName + " is " + price);
			
		int quantity = 3;
		int priceWithQuantity = search(itemName, quantity);
			
		System.out.println("The price for " + quantity + " " + itemName + " is " + priceWithQuantity);
		
		itemName = "French Fries";
		price = search(itemName);
			
		System.out.println("\nThe price of the " + itemName + " is " + price);
		
		quantity = 2;
		priceWithQuantity = search(itemName, quantity);
			
		System.out.println("The price for " + quantity + " " + itemName + " is " + priceWithQuantity);
		
		itemName = "Butter Popcorn";
		price = search(itemName);
			
		System.out.println("\nThe price of the " + itemName + " is " + price);
		
		quantity = 3;
		priceWithQuantity = search(itemName, quantity);
			
		System.out.println("The price for " + quantity + " " + itemName + " is " + priceWithQuantity);
	}
}