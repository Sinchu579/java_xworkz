class Zomato{
	
	public static void search(String foodName){
		System.out.println("search started");
		
		System.out.println("Name of the food is " + foodName);
		System.out.println("Price of the " +  foodName + " is 179");
		
		System.out.println("search ended");
	}
	
	public static void main(String food[]){
		System.out.println("main started");
		
		search("Biriyani");
		
		System.out.println("main ended");
	}
}