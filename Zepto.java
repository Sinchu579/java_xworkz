class Zepto{
	
	public static int search(String item){
		
		int price = 0;
		
		if(item == "Almonds Mini Cake"){
			price = 47;
		}
		
		else if(item == "Venilla Mini Cake"){
			price = 52;
		}
		
		else if(item == "Chocolate Brownie"){
			price = 61;
		}
		
		else if(item == "Banana Walnut Cake"){
			price = 101;
		}
		
		else if(item == "Chocolate Chip Cookies"){
			price = 275;
		}
		
		else if(item == "Marbel Cake"){
			price = 98;
		}
		
		else if(item == "Roasted Almond Cookies"){
			price = 80;
		}
		
		else if(item == "Venilla Sponge Cake"){
			price = 79;
		}
		
		else if(item == "Banana Tea Cake"){
			price = 80;
		}
		
		else if(item == "Fruit and Nut Cake"){
			price = 129;
		}
		
		else if(item == "Mawa Cake"){
			price = 83;
		}
		
		else if(item == "Eggless Walnut Brownie"){
			price = 91;
		}
		
		else if(item == "Venilla Choco Chip"){
			price = 65;
		}
		
		else if(item == "Milky Mist Skyr"){
			price = 280;
		}
		
		else if(item == "Strawberry Lassi"){
			price = 20;
		}
		
		else if(item == "Mango Lassi"){
			price = 95;
		}
		
		else if(item == "Venilla Soy Milk"){
			price = 136;
		}
		
		else if(item == "Almond Milk"){
			price = 235;
		}
		
		else if(item == "Blueberry Protien Shake"){
			price = 60;
		}
		
		else if(item == "Belgian Chocolate Milkshake"){
			price = 38;
		}
		
		else if(item == "Venilla Milkshake"){
			price = 38;
		}
		
		else if(item == "Kesar Milk Drink"){
			price = 25;
		}
		
		else if(item == "Strawberry Milkshake"){
			price = 32;
		}
		
		else if(item == "Cheese Corn Chips"){
			price = 94;
		}
		
		else if(item == "Falahari Mixture"){
			price = 94;
		}
		
		else if(item == "Haldiram's Bujia"){
			price = 60;
		}
		
		else if(item == "Haldiram's Aloo Bujia"){
			price = 100;
		}
		
		else if(item == "Haldiram's Khatta Meetha"){
			price = 189;
		}
		
		else if(item == "Makhana Mixture"){
			price = 89;
		}
		
		else if(item == "Dry Fruit Burfi"){
			price = 164;
		}
		
		return price;
		
	}
	
	public static int search(String item, int quantity){
		
		int price = 0;
		
		if(item == "Almonds Mini Cake"){
			price = 47 * quantity;
		}
		
		else if(item == "Venilla Mini Cake"){
			price = 52 * quantity;
		}
		
		else if(item == "Chocolate Brownie"){
			price = 61 * quantity;
		}
		
		else if(item == "Banana Walnut Cake"){
			price = 101 * quantity;
		}
		
		else if(item == "Chocolate Chip Cookies"){
			price = 275 * quantity;
		}
		
		else if(item == "Marbel Cake"){
			price = 98 * quantity;
		}
		
		else if(item == "Roasted Almond Cookies"){
			price = 80 * quantity;
		}
		
		else if(item == "Venilla Sponge Cake"){
			price = 79 * quantity;
		}
		
		else if(item == "Banana Tea Cake"){
			price = 80 * quantity;
		}
		
		else if(item == "Fruit and Nut Cake"){
			price = 129 * quantity;
		}
		
		else if(item == "Mawa Cake"){
			price = 83 * quantity;
		}
		
		else if(item == "Eggless Walnut Brownie"){
			price = 91 * quantity;
		}
		
		else if(item == "Venilla Choco Chip"){
			price = 65 * quantity;
		}
		
		else if(item == "Milky Mist Skyr"){
			price = 280 * quantity;
		}
		
		else if(item == "Strawberry Lassi"){
			price = 20 * quantity;
		}
		
		else if(item == "Mango Lassi"){
			price = 95 * quantity;
		}
		
		else if(item == "Venilla Soy Milk"){
			price = 136 * quantity;
		}
		
		else if(item == "Almond Milk"){
			price = 235 * quantity;
		}
		
		else if(item == "Blueberry Protien Shake"){
			price = 60 * quantity;
		}
		
		else if(item == "Belgian Chocolate Milkshake"){
			price = 38 * quantity;
		}
		
		else if(item == "Venilla Milkshake"){
			price = 38 * quantity;
		}
		
		else if(item == "Kesar Milk Drink"){
			price = 25 * quantity;
		}
		
		else if(item == "Strawberry Milkshake"){
			price = 32 * quantity;
		}
		
		else if(item == "Cheese Corn Chips"){
			price = 94 * quantity;
		}
		
		else if(item == "Falahari Mixture"){
			price = 94 * quantity;
		}
		
		else if(item == "Haldiram's Bujia"){
			price = 60 * quantity;
		}
		
		else if(item == "Haldiram's Aloo Bujia"){
			price = 100 * quantity;
		}
		
		else if(item == "Haldiram's Khatta Meetha"){
			price = 189 * quantity;
		}
		
		else if(item == "Makhana Mixture"){
			price = 89 * quantity;
		}
		
		else if(item == "Dry Fruit Burfi"){
			price = 164 * quantity;
		}
		
		return price;
		
	}
	
	public static void main(String food[]){
			
		String item = "Chocolate Brownie";
		int price = search(item);
			
		System.out.println("The price of the " + item + " is " + price);
			
		int quantity = 5;
		int priceWithQuantity = search(item, quantity);
			
		System.out.println("The price for " + quantity + " " + item + " is " + priceWithQuantity);
		
		item = "Venilla Milkshake";
		price = search(item);
			
		System.out.println("\nThe price of the " + item + " is " + price);
		
		quantity = 3;
		priceWithQuantity = search(item, quantity);
			
		System.out.println("The price for " + quantity + " " + item + " is " + priceWithQuantity);
		
		item = "Mango Lassi";
		price = search(item);
			
		System.out.println("\nThe price of the " + item + " is " + price);
		
		quantity = 2;
		priceWithQuantity = search(item, quantity);
			
		System.out.println("The price for " + quantity + " " + item + " is " + priceWithQuantity);
	}
}