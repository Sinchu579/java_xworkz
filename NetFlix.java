class NetFlix{
	
	public static void main(String ott[]){
		
		String kannadaMovies[] = {"Bagheera", "Saptha Sagaradaache Ello - Side A", "Saptha Sagaradaache Ello - Side B", "U Turn",
								"Govinda Govinda", "Tatsama Tadbhava", "Lucia", "Rangi Taranga", "Operation Alamelamma", 
								"Bell Bottom", "Gentleman", "Gultoo", "Mayabazar", "Aa Karrala Ratri", "Shivaji Surathkal",
								"Devaki", "Nanna Prakara", "Amruthadhare", "Eddelu Manjunatha", "Mussanje Maatu", "Chakravyuha", 
								"Mata", "Birbal Trilogy: Case1-Finding Vajramuni", "Thithi", "Rama Rama Re"};
								
		String teluguMovies[] = {"Saripodhaa Sanivaaram", "Lucky Baskar", "Hanuman", "Pushpa 2: The Rule", "Guntur karam", "Hi Nanna",
								 "Salaar", "Tillu Square", "They Call Him OG", "Ustaad Bhagat Singh", "Mr.Bachchan", "Love Today",
								 "Rama Banam", "Pakka Commercial", "Meter", "Butta Bomma", "Virata Parvam", "Pitta Kathalu", 
								 "Cinema Bandi", "Bheeshma", "Ala Vaikuntapurramulo", "Andala Rakshasi", "Rajadhi Raja", "Sammohanam",
								 "Oohalu Gusagusalade"};
								 
		String malayalamMovies[] = {"Anweshippin Kandethum", "Iratta", "Nayattu", "Kurup", "Irul", "Forensic", "Kaapa", "Kappela", 
									"Minnal Murali", "Thallumaala", "Chatha Pacha", "RDX: Robert Dony Xavier", "Njan Prakashan",
									"Aadu 2", "Manjummel Boys", "Bangalore Days", "Kumbalangi Nights", "Sudani from Nigeria",
									"Varane Avashyamund", "Ullozhukku", "Angamaly Diaries", "RekhaChithram", "Vikrithi", "Uyare",
									"Jana Gana Mana"};
									
		String englishWebseries[] = {"Stranger Things", "The Queen's Gambit", "Black Mirror", "Peaky Blinders", "Mindhunter",
									 "Ozark", "Narcos", "Breaking Bad", "Better Call Saul", "The Crown", "Bridgerton", "BEEF",
									 "The Witcher", "Baby Reindeer", "The Sandman", "Dark", "House of Cards", 
									 "Orange Is the New Black", "Avatar: The Last Airbender", "Daredevil", "Locke and Key", 
									 "The Diplomat", "Bodyguard", "Love, Death and Robots", "You"};
		String hindiWebseries[] = {"Sacred Games", "Delhi Crime", "Guns and Gulaabs", "Heeramandi: The Diamond Bazar", "Little Things",
								   "Jamtara - Sabka Number Ayega", "Maamla Legal Hai", "Rana Naidu", "Aranyak", "Yeh Kaali Kaali Ankhein",
								   "IC 814: The Kandahar Hijack", "Mismatched", "She", "Tribhuvan Mishra: CA Topper", "Ghoul",
								   "Dabba Cartel", "Killer Soup", "Mai: A Mother's Rage", "Typewriter", "Hasmukh", "Bard of Blood",
								   "Selection Day", "Taj Mahal 1989", "Betaal", "Khakee: The Bihar Chapter"};
		
		System.out.println("Number of Kannada movies in Netflix:");
		System.out.println(kannadaMovies.length);
		System.out.println("List of Kannada movies available in Netflix:");
		for(String kannadaMovie : kannadaMovies){
			System.out.println(kannadaMovie);
		}
		
		System.out.println("\nNumber of Telugu movies in Netflix:");
		System.out.println(teluguMovies.length);
		System.out.println("List of Telugu movies available in Netflix:");
		for(String teluguMovie : teluguMovies){
			System.out.println(teluguMovie);
		}
		
		System.out.println("\nNumber of Malayalam movies in Netflix:");
		System.out.println(malayalamMovies.length);
		System.out.println("List of Malayalam movies available in Netflix:");
		for(String malayalamMovie : malayalamMovies){
			System.out.println(malayalamMovie);
		}
		
		System.out.println("\nNumber of English webseries in Netflix:");
		System.out.println(englishWebseries.length);
		System.out.println("List of English webseries available on Netflix:");
		for(String eWebseries : englishWebseries){
			System.out.println(eWebseries);
		}
		
		System.out.println("\nNumber of Hindi webseries in Netflix:");
		System.out.println(hindiWebseries.length);
		System.out.println("List of Hindi webseries available in Netflix:");
		for(String hWebseries : hindiWebseries){
			System.out.println(hWebseries);
		}	
	}
}