class InstaMart{
	
	public static int search(String item){
		
		int price = 0;
		
		if(item == "Motichoor Laddu"){
			price = 167;
		}
		
		else if(item == "Milk Cake"){
			price = 89;
		}
		
		else if(item == "Kaju Katli"){
			price = 288;
		}
		
		else if(item == "Mysore Pak"){
			price = 195;
		}
		
		else if(item == "Soanpapdi"){
			price = 59;
		}
		
		else if(item == "Gulab Jamun Tin"){
			price = 67;
		}
		
		else if(item == "Doodh Peda"){
			price = 167;
		}
		
		else if(item == "Peanut Chikki"){
			price = 49;
		}
		
		else if(item == "Besan Laddu"){
			price = 167;
		}
		
		else if(item == "Dharwad Peda"){
			price = 143;
		}
		
		else if(item == "Rasgulla Tin"){
			price = 125;
		}
		
		else if(item == "Coconut Burfi"){
			price = 75;
		}
		
		else if(item == "Ragi Laddu"){
			price = 148;
		}
		
		else if(item == "Dark Chocolate"){
			price = 144;
		}
		
		else if(item == "Dairy Milk"){
			price = 99;
		}
		
		else if(item == "Almond Ice-Cream"){
			price = 80;
		}
		
		else if(item == "Coconut Ice-Cream"){
			price = 350;
		}
		
		else if(item == "Pulpy Orange Juice"){
			price = 72;
		}
		
		else if(item == "Coconut Water"){
			price = 98;
		}
		
		else if(item == "Maaza Mango Drink"){
			price = 93;
		}
		
		else if(item == "Frooti Mango Drink"){
			price = 101;
		}
		
		else if(item == "Jungle Litchi"){
			price = 59;
		}
		
		else if(item == "Dragon Fruit"){
			price = 51;
		}
		
		else if(item == "Watermelon"){
			price = 121;
		}
		
		else if(item == "Ice Apple"){
			price = 127;
		}
		
		else if(item == "Blue Berry"){
			price = 230;
		}
		
		else if(item == "Pomegranate"){
			price = 120;
		}
		
		else if(item == "Avocado"){
			price = 70;
		}
		
		else if(item == "Ooty Strawberry"){
			price = 165;
		}
		
		else if(item == "Green Pear"){
			price = 155;
		}
		
		return price;
		
	}
	
	public static int search(String item, int quantity){
		
		int price = 0;
		
		if(item == "Motichoor Laddu"){
			price = 167 * quantity;
		}
		
		else if(item == "Milk Cake"){
			price = 89 * quantity;
		}
		
		else if(item == "Kaju Katli"){
			price = 288 * quantity;
		}
		
		else if(item == "Mysore Pak"){
			price = 195 * quantity;
		}
		
		else if(item == "Soanpapdi"){
			price = 59 * quantity;
		}
		
		else if(item == "Gulab Jamun Tin"){
			price = 67 * quantity;
		}
		
		else if(item == "Doodh Peda"){
			price = 167 * quantity;
		}
		
		else if(item == "Peanut Chikki"){
			price = 49 * quantity;
		}
		
		else if(item == "Besan Laddu"){
			price = 167 * quantity;
		}
		
		else if(item == "Dharwad Peda"){
			price = 143 * quantity;
		}
		
		else if(item == "Rasgulla"){
			price = 125 * quantity;
		}
		
		else if(item == "Coconut Burfi"){
			price = 75 * quantity;
		}
		
		else if(item == "Ragi Laddu"){
			price = 148 * quantity;
		}
		
		else if(item == "Dark Chocolate"){
			price = 144 * quantity;
		}
		
		else if(item == "Dairy Milk"){
			price = 99 * quantity;
		}
		
		else if(item == "Almond Ice-Cream"){
			price = 80 * quantity;
		}
		
		else if(item == "Coconut Ice-Cream"){
			price = 350 * quantity;
		}
		
		else if(item == "Pulpy Orange Juice"){
			price = 72 * quantity;
		}
		
		else if(item == "Coconut Water"){
			price = 98 * quantity;
		}
		
		else if(item == "Maaza Mango Drink"){
			price = 93 * quantity;
		}
		
		else if(item == "Frooti Mango Drink"){
			price = 101 * quantity;
		}
		
		else if(item == "Jungle Litchi"){
			price = 59 * quantity;
		}
		
		else if(item == "Dragon Fruit"){
			price = 51 * quantity;
		}
		
		else if(item == "Watermelon"){
			price = 121 * quantity;
		}
		
		else if(item == "Ice Apple"){
			price = 127 * quantity;
		}
		
		else if(item == "Blue Berry"){
			price = 230 * quantity;
		}
		
		else if(item == "Pomegranate"){
			price = 120 * quantity;
		}
		
		else if(item == "Avocado"){
			price = 70 * quantity;
		}
		
		else if(item == "Ooty Strawberry"){
			price = 165 * quantity;
		}
		
		else if(item == "Green Pear"){
			price = 155 * quantity;
		}
		
		return price;	
	}
	
	public static void main(String food[]){
			
		String item = "Gulab Jamun Tin";
		int price = search(item);
			
		System.out.println("The price of the " + item + " is " + price);
			
		int quantity = 4;
		int priceWithQuantity = search(item, quantity);
			
		System.out.println("The price for " + quantity + " " + item + " is " + priceWithQuantity);
		
		item = "Pulpy Orange Juice";
		price = search(item);
			
		System.out.println("\nThe price of the " + item + " is " + price);
		
		quantity = 3;
		priceWithQuantity = search(item, quantity);
			
		System.out.println("The price for " + quantity + " " + item + " is " + priceWithQuantity);
		
		item = "Coconut Burfi";
		price = search(item);
			
		System.out.println("\nThe price of the " + item + " is " + price);
		
		quantity = 2;
		priceWithQuantity = search(item, quantity);
			
		System.out.println("The price for " + quantity + " " + item + " is " + priceWithQuantity);
	}
}