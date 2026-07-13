class Bakery{
	
	public static void main(String bake[]){
		
		String name = "Iyengar";
		String sweets[] = {"Gulab Jamun", "Rasgulla", "Ras Malai", "Kalakand", "Barfi", "Kaju Katli", "Badam Halwa", "Anjeer Roll",
						   "Motichoor", "Mysore Pak", "Soan Papadi", "Jalebi", "Ghevar", "Agra Petha", "Kulfi", "Gajar Halwa"};
						   
		String cakes[] = {"Chocolate Truffle", "Black Forest", "Devil's Food", "Red Velvet", "Vanilla Bean", "Pineapple", "Mango Cake",
		                  "Strawberry Shortcake", "Rasmalai Cake", "Butterscotch", "KitKat Cake", "Cheesecake", "Pound Cake",
						  "Angel Food Cake"};
						  
		System.out.println("Name of the bakery is: " + name);
		
		System.out.println("\nList of sweets in the bakery are");
		for(String sweet : sweets){
			System.out.println(sweet);
		}
		System.out.println("\nList of cakes in the bakery are:");
		for(String cake : cakes){
			System.out.println(cake);
		}
	}
}