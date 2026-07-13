class Hotel{
	
	public static void main(String food[]){
		
		String name = "Punyashree Naati Style";
		String area = "Vijayanagar";
		String vegMenus[] = {"Panner Manchuri", "Panner", "Ranner Chilly", "Ranner Pepper;s Dry", "Mushroom Pepper's Dry",
							 "Mushroom Kabab", "Panner Kabab", "Veg Fried Rice", "Ghee Rice", "Jeera Rice", "Veg Biriyani",
							 "Mushroom Biriyani", "Panner Biriyani", "Veg Hydrabadi", "Veg Kollapuri", "Kaju Masala",
							 "Paneer Butter Masala", "Mushroom Butter Masala", "Paneer Kollapuri", "Mushroom Kollapuri", 
							 "Panner Tikka Masala", "Mix Veg Curry", "Veg Kalai", "Green peas Masala", "Dal Fry"};
							 
		String nonVegMenus[] = {"Tandoori Chicken", "Chicken Tikka", "Tandoori Kabab", "Chicken Biriyani", "Chicken Kabab",
								"Egg Fried Rice", "Chicken Fried Rice", "Mutton Biriyani", "Egg Biriyani", "Biriyani Rice",
								"Mutton Kurma", "Mutton Chaps", "Mutton Masala", "Mutton Fry", "Mutton Ghee Roast", "Nalli Kurma",
								"Nalli Fry", "Mutton Chilly", "Mutton Liver Fry", "Mutton Dry", "Kaal Soup", "Chicken Fry", "Chicken Cilli",
								"Garlic Chicken", "Chicken 65", "Ginger Chicken", "Lolly Pop Dry", "Lemon Chicken", "Chicken Ghee Roast Dry"};
		
		int noOfWorkers = 20;
		long contactNo = 9108174628L;
		
		System.out.println("Name of the hotel is: " + name);
		System.out.println("Hotel located in the area: " + area);
		System.out.println("Number of workers in the hotel are: " + noOfWorkers);
		System.out.println("The cantact number is: " + contactNo);
		
		System.out.println("\nList of Veg menus are:");
		for(String vegMenu: vegMenus){
			System.out.println(vegMenu);
		}
		
		System.out.println("\nList of Non-Veg menus are:");
		for(String nonVegMenu: nonVegMenus){
			System.out.println(nonVegMenu);
		}
		
	}
}