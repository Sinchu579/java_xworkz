class GopalanMall{
	
	static String shops[] = {"Star Bazaar", "Zudio", "Max Fashion", "Reliance Trends", "Showoff", "Go Colors", "Bata", "Ximi Vogue",
						  "McDonald's", "Burger King", "KFC", "Domino's Pizza", "Barbeque Nation", "Gopalan Cinemas"};
	
	public static void main(String mall[]){
		
		System.out.println("Number of shops in Gopalan Mall:");
		System.out.println(shops.length);
		System.out.println("List of shops in the Gopalan Mall:");
		for(String shop: shops){
			System.out.println(shop);
		}	
	}
}