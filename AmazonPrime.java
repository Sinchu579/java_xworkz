class AmazonPrime{
	static String englishWebseries[] = {"The Boys", "Fallout", "Reacher", "Fleabag", "Mr. & Mrs.Smith", "The Lord of the Rings: The Rings of Power",
									 "Tom Clancy's Jack Ryan", "Invincible", "Good Omens", "The Marvelous Mrs.Maisel", "Upload",
									 "The Wheel of Time", "The Devil's Hour", "The Man in the High Castle", "Deadloch", "Daisy Jones and The Six",
									 "Hunters", "Swarm", "The Legend of Vox Machina", "The English", "The Rig", "The Peripheral",
									 "Goliath", "Carnival Row", "Outer Range"};
									 
	static String hindiWebseries[] = {"Mirzapur", "The Family man", "Paatal Lok", "Farsi", "Panchayat", "Made in Heaven", "Dahaad",
								   "Inside Edge", "Jubilee", "Hostel Daze", "Poacher", "Citadel: Honey Bunny", "Breathe", 
								   "Breathe: Into the Shadows", "Guilty Minds", "Bandish Bandits", "Four More Shots Please!", 
								   "Call me Bae", "Gutar Gu", "Crash Course", "Chacha Vidhaayak Hain Humare", "The Forgotten Army - Azaadi Ke Liye", 
								   "Laakhon Mein Ek", "The Last Hour", "Patal Lok: The Grey Land"};
								   
	static String kannadaMovies[] = {"Kanthara", "KGF Chapter 1", "KGF Chapter 2", "Dia", "Love Mocktail", "777 Charlie", "Rathnan Prapancha",
								  "Avane Srimannarayana", "Kavaludaari", "Aachar and Co.", "Yuvarathna", "GantuMoote", "Godhi Banna Sadharana Mykattu",
								  "Humble Polotician Nograj", "Katheyondu Shuruvagide", "ACT-1978", "French Biriyani", "Kranti",
								  "Madhagaja", "Gurudev Hoysala", "Rustum", "Dollu", "Ikkat", "Ondu Shikariya Kathe", "Man of the Match"};
								  
	static String teluguMovies[] = {"Pushpa: The Rise", "Rangasthalam", "Sarileru Neekevvaru", "Kalki 2898 AD", "Sahoo", "Vakeel Saab",
								 "Evaru", "Goodachari", "Drushyam 2", "HIT: The First Case", "Agent Sai Srinivasa Athreya", "Mahanati",
								 "Jathi Ratnalu", "Maharshi", "C/o Kancharapalem", "Nani's Gand Leader", "Majili", "Brochevarevarura",
								 "Oh! Baby", "Ye Maaya Chesaave", "Ala Modalaindi", "Dear Comrade", "Venky Mama", "Gopala Gopala",
								 "F2 - Fun and Frustration"};
	static String tamilMovies[] = {"Master", "Jai Bhim", "Soorarai Pottru", "Sarpatta Parambarai", "Vettaiyan", "Asuran", "Pariyerum Perumal",
								"Anbe Sivam", "Vada Chennai", "Peranbu", "Pudhupettai", "Maargan", "Hit List - Tamil", "Mafia: Chapter 1",
								"Manmadhan", "Karuppu", "Ace", "Thiruchitrambalam", "Maaveeran", "TN 2026", "Thalaivan Thalaivii",
								"Alai Payuthey", "Dada", "Varisu", "Taramani"};
	
	public static void main(String ott[]){
		
		System.out.println("Number of English webseries in Amazon Prime:");
		System.out.println(englishWebseries.length);
		System.out.println("List of English webseries available in Amazon Prime:");
		for(String eWebseries : englishWebseries){
			System.out.println(eWebseries);
		}
		
		System.out.println("\nNumber of Hindi webseries in Amazon Prime:");
		System.out.println(hindiWebseries.length);
		System.out.println("List of Hindi webseries available in Amazon Prime:");
		for(String hWebseries : hindiWebseries){
			System.out.println(hWebseries);
		}
		
		System.out.println("\nNumber of Kannada movies in Amazon Prime:");
		System.out.println(kannadaMovies.length);
		System.out.println("List of Kannada movies available in Amazon Prime");
		for(String kannadaMovie: kannadaMovies){
			System.out.println(kannadaMovie);
		}
		
		System.out.println("\nNumber of Telugu movies in Amazon Prime:");
		System.out.println(teluguMovies.length);
		System.out.println("List of Telugu movies available in Amazon Prime");
		for(String teluguMovie : teluguMovies){
			System.out.println(teluguMovie);
		}
		
		System.out.println("\nNumber of Tamil movies in Amazon Prime:");
		System.out.println(tamilMovies.length);
		System.out.println("List of Tamil movies available in Amazon Prime");
	    for(String tamilMovie : tamilMovies){
			System.out.println(tamilMovie);
		}
			
	}
}