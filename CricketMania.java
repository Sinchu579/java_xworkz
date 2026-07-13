class CricketMania{
	
	static String mensTeams[] = {"India", "Australia", "New Zealand", "England", "South Africa", "Pakisthan", "West Indies",
								  "Sri Lanka", "Bangladesh", "Afghanistan"};
								  
	static String womensTeams[] = {"Auatralia", "England", "India", "South Africa", "New Zealand", "West Indies", "Sri Lanka",
								   "Pakistan", "Bangladesh", "Ireland/Thailand"};
								   
	static String topBatsmens[] = {"Joe Root", "Daryl Mitchell", "Abhishek Sharma", "Harry Brook", "Shubman Gill", "Travis Head",
								"Ishan Kishan", "Virat Kohli", "Sahibzada Farhan", "Phil Salt"};
								
	static String topBatsWomens[] = {"Georgia Voll", "Smriti Mandhana", "Laura Wolvaardt", "Beth Mooney", "Hayley Matthews",
								  "Phoebe Litchfield", "Ashleigh Gardner", "Shafali Verma", "Tahlia McGrath", "Harmanpreet Kaur"};
								  
	static String topMenBowlers[] = {"Jasprit Bumrah", "Matt Henry", "Rashid Khan", "Noman Ali", "Abrar Ahmed", "Varun Chakravarthy",
								   "Mitchell Starc", "Jofra Archer", "Keshav maharaj", "Adil Rashid"};
								   
	static String topWomenBowlers[] = {"Sree Charani", "Charlie Dean", "Linsey Smith", "Sophie Eccolestone", "Deepti Sharma", 
								  "Nonkulukelo Mlaba", "Sadia Iqbal", "Lauren Bell", "Annabel Sutherland", "Nashra Sundhu"};
	
	public static void main(String teams[]){
								  
		System.out.println("List of top 10 Men's team in cricket mania:");
		for(String mensTeam : mensTeams){
			System.out.println(mensTeam);
		}
		
		System.out.println("\nList of top 10 Women's team in cricket mania:");
		for(String womensTeam : womensTeams){
			System.out.println(womensTeam);
		}
		
		System.out.println("\nList of top ten Batsmen in cricket mania:");
		for(String topBatsmen : topBatsmens){
			System.out.println(topBatsmen);
		}
		
		System.out.println("\nList of top ten Batswomen in cricket mania:");
		for(String topBatsWomen : topBatsWomens){
			System.out.println(topBatsWomen);
		}
		
		System.out.println("\nList of top ten Men's Bowlers in cricket mania:");
		for(String topMenBowler : topMenBowlers){
			System.out.println(topMenBowler);
		}

		System.out.println("\nList of top ten Women's Bowlers in cricket mania:");
		for(String topWomenBowler : topWomenBowlers){
			System.out.println(topWomenBowler);
		}
	}	
	
}