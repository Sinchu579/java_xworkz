class Zomato{
	
	public static int search(String foodName){
		
		int price = 0;
		
		if(foodName == "Veg Korma"){
			price = 189;
		}
		
		else if(foodName == "Shahi Paneer"){
			price = 310;
		}
		
		else if(foodName == "Egg Burji"){
			price = 84;
		}
		
		else if(foodName == "Chicken Manchurian"){
			price = 295;
		}
		
		else if(foodName == "Boneless Chicken Kebab"){
			price = 147;
		}
		
		else if(foodName == "Mutton Pepper Dry"){
			price = 220;
		}
		
		else if(foodName == "Chilly Chicken Boneless"){
			price = 152;
		}
		
		else if(foodName == "Grilled Chicken"){
			price = 252;
		}
		
		else if(foodName == "Egg Omelette"){
			price = 84;
		}
		
		else if(foodName == "Chicken Biryani"){
			price = 231;
		}
		
		else if(foodName == "Egg Fried Rice"){
			price = 215;
		}
		
		else if(foodName == "Curd Rice"){
			price = 145;
		}
		
		else if(foodName == "Jeera Rice"){
			price = 150;
		}
		
		else if(foodName == "Ghee Rice"){
			price = 120;
		}
		
		else if(foodName == "Egg Biryani"){
			price = 225;
		}
		
		else if(foodName == "Veg Biryani"){
			price = 215;
		}
		
		else if(foodName == "Chicken Fried Rice"){
			price = 245;
		}
		
		else if(foodName == "Veg Fried Rice"){
			price = 200;
		}
		
		else if(foodName == "Egg Masala"){
			price = 126;
		}
		
		else if(foodName == "Butter Chicken"){
			price = 175;
		}
		
		else if(foodName == "Chicken Varaval"){
			price = 169;
		}
		
		else if(foodName == "Mutton Kurma"){
			price = 252;
		}
		
		else if(foodName == "Malabar Parotta"){
			price = 37;
		}
		
		else if(foodName == "Dry Chapati"){
			price = 32;
		}
		
		else if(foodName == "Paneer Chilly Dry"){
			price = 152;
		}
		
		else if(foodName == "Gobi Manchurian"){
			price = 125;
		}
		
		else if(foodName == "Paneer Butter Masala"){
			price = 155;
		}
		
		else if(foodName == "Dal Fry"){
			price = 85;
		}
		
		else if(foodName == "Chicken Shawarma"){
			price = 105;
		}
		
		else if(foodName == "Mango Falooda"){
			price = 274;
		}
		
		return price;
		
	}
	
	public static int search(String foodName, int quantity){
		
		int price = 0;
		
		if(foodName == "Veg Korma"){
			price = 189 * quantity;
		}
		
		else if(foodName == "Shahi Paneer"){
			price = 310 * quantity;
		}
		
		else if(foodName == "Egg Burji"){
			price = 84 * quantity;
		}
		
		else if(foodName == "Chicken Manchurian"){
			price = 295 * quantity;
		}
		
		else if(foodName == "Boneless Chicken Kebab"){
			price = 147 * quantity;
		}
		
		else if(foodName == "Mutton Pepper Dry"){
			price = 220 * quantity;
		}
		
		else if(foodName == "Chilly Chicken Boneless"){
			price = 152 * quantity;
		}
		
		else if(foodName == "Grilled Chicken"){
			price = 252 * quantity;
		}
		
		else if(foodName == "Egg Omelette"){
			price = 84 * quantity;
		}
		
		else if(foodName == "Chicken Biryani"){
			price = 231 * quantity;
		}
		
		else if(foodName == "Egg Fried Rice"){
			price = 215 * quantity;
		}
		
		else if(foodName == "Curd Rice"){
			price = 145 * quantity;
		}
		
		else if(foodName == "Jeera Rice"){
			price = 150 * quantity;
		}
		
		else if(foodName == "Ghee Rice"){
			price = 120 * quantity;
		}
		
		else if(foodName == "Egg Biryani"){
			price = 225 * quantity;
		}
		
		else if(foodName == "Veg Biryani"){
			price = 215 * quantity;
		}
		
		else if(foodName == "Chicken Fried Rice"){
			price = 245 * quantity;
		}
		
		else if(foodName == "Veg Fried Rice"){
			price = 200 * quantity;
		}
		
		else if(foodName == "Egg Masala"){
			price = 126 * quantity;
		}
		
		else if(foodName == "Butter Chicken"){
			price = 175 * quantity;
		}
		
		else if(foodName == "Chicken Varaval"){
			price = 169 * quantity;
		}
		
		else if(foodName == "Mutton Kurma"){
			price = 252 * quantity;
		}
		
		else if(foodName == "Malabar Parotta"){
			price = 37 * quantity;
		}
		
		else if(foodName == "Dry Chapati"){
			price = 32 * quantity;
		}
		
		else if(foodName == "Paneer Chilly Dry"){
			price = 152 * quantity;
		}
		
		else if(foodName == "Gobi Manchurian"){
			price = 125 * quantity;
		}
		
		else if(foodName == "Paneer Butter Masala"){
			price = 155 * quantity;
		}
		
		else if(foodName == "Dal Fry"){
			price = 85 * quantity;
		}
		
		else if(foodName == "Chicken Shawarma"){
			price = 105 * quantity;
		}
		
		else if(foodName == "Mango Falooda"){
			price = 274 * quantity;
		}
		
		return price;
			
	}
	
	public static void main(String food[]){
			
		String foodName = "Chicken Shawarma";
		int price = search(foodName);
			
		System.out.println("The price of the " + foodName + " is " + price);
			
		int quantity = 3;
		int priceWithQuantity = search(foodName, quantity);
			
		System.out.println("The price for " + quantity + " " + foodName + " is " + priceWithQuantity);
		
		foodName = "Mango Falooda";
		price = search(foodName);
			
		System.out.println("\nThe price of the " + foodName + " is " + price);
		
		quantity = 5;
		priceWithQuantity = search(foodName, quantity);
			
		System.out.println("The price for " + quantity + " " + foodName + " is " + priceWithQuantity);
		
		foodName = "Mutton Kurma";
		price = search(foodName);
			
		System.out.println("\nThe price of the " + foodName + " is " + price);
		
		quantity = 2;
		priceWithQuantity = search(foodName, quantity);
			
		System.out.println("The price for " + quantity + " " + foodName + " is " + priceWithQuantity);
	}
}