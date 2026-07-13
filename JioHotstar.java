class JioHotstar{
	
	static String kannadaSerials[] = {"Bhagyalakshmi", "Pavithra Bandhana", "Gowri Kalyana", "Muddu Sose", "Raani", "Aase", 
								   "Nandagokula", "Premakavya", "Bhargavi LL.B", "Ninna Jothe Nanna Kathe", "Guru Raghavendra Vaibhava",
								   "Sri Devi Mahathme", "Shri Renuka Yellamma", "Radha Krishna", "Agnisakshi", "Shri Gandhada Gudi",
								   "Maryadhe Ramanna", "Gowri Shankara", "Jai Lalitha", "Anupama", "Vasudeva Kutumba", "Sharade",
								   "Nee Iralu Jotheyali", "Snehada Kadalali", "Preethigagi"};
								   
	static String teluguSerials[] = {"Brahma Mudi", "Karthika Deepam", "Gunde Ninda Gudi Gantalu", "Illu Illalu Pillalu", "Podarillu",
								  "Intinti Ramayanam", "Palike Bangaramayenaa", "Ye Devi Varamo Neevu", "Vaarasuralu", "Saptapadi",
								  "Paape Maa Jeevanajyothi", "Godavari", "Ninnu Kori", "Nindu Manasulu", "Chinni", "Maguva O Maguva",
								  "Mounaraagam", "Kumkuma Puvvu", "Intinti Gruhalakshmi", "Vadinamma", "Krishna Mukunda Murari",
								  "Ennenno Janmala Bandham", "Janaki Kalaganaledu", "Nuvvu Leka Nenu Lenu", "Vantalakka"};
								  
	static String tamilSerials[] = {"Pandian Stores 2", "Malli", "Kanne Kalaimaane", "Cheran Viyabari", "Chellamma", "Aaha Kalyanam",
								 "Sakthi", "Baakiyalakshmi", "Katrukenna Veli", "Modhalum Kadhalum", "The Good Wife", "Bharathi Kadhalum",
								 "Mouna Raagam", "Raja Rani", "Kanaa Kaanum Kaalangal", "Saravanam Meenatchi", "Deivam Thandha Veedu",
								 "Neeli", "Vinnaithaandi Varuvaayaa", "Andal Azhagar", "Siragadikka Aasai", "Mahanadhi", "Thangam",
								 "Office", "Kalyanam Mudhal Kadhal Varai"};
								  
	static String hindiMovies[] = {"12th Fail", "Dangal", "Bajrangi Bhaijaan", "Chak De! India", "Dilwale Dulhania Le Jayenge",
								"Drishyam", "Freddy", "Andhadhum", "Tanhaji: The Unsung Warrior", "Jolly LLB", "Hum Saath-Saath Hain",
								"Hum Aapke Hain Koun", "Vivah", "Badhaai Ho", "Devdas", "Angrezi Medium", "Housefull", "Dil Bechara",
								"Dhurandhar: The Revenge", "Gaslight", "Apurva", "Gulmohar", "Govinda Naam Mera", "Patna Shuklaa", "Love Sonia"};
								
	static String englishMovies[] = {"Avatar: The Way of Water", "Avengers: Endgame", "Deadpool & Wolverine", "Ford v Ferrari", 
								  "Harry Potter and the Sorcerer's Stone", "Harry Potter and the Chamber of Secrets", "Inside Out",
								  "Frozen 2", "Pirates of the Caribbean: On Stranger Tides", "Jungle Cruise", "Life of Pi", 
								  "Aladdin", "Cruella", "Dead Poets Society", "Toy Story 3", "Ready or Not", "Rocketry: The Nambi Effect",
								  "Million Dollar Arm", "The Odd Life of Timothy Green", "Captain America: Civil War", "War Horse", 
								  "The Fifth Estate", "Avengers: Infinity War", "Nobody", "Zootopia 2"};
	
	public static void main(String ott[]){
		
		System.out.println("Number of Kannada serials in Jiohotstar:");
		System.out.println(kannadaSerials.length);
		System.out.println("List of Kannada serials in Jiohotstar:");
		for(String kannadaSerial : kannadaSerials){
			System.out.println(kannadaSerial);
		}
		
		System.out.println("\nNumber of Telugu serials in Jiohotstar:");
		System.out.println(teluguSerials.length);
		System.out.println("List of Telugu serials in Jiohotstar:");
		for(String teluguSerial: teluguSerials){
			System.out.println(teluguSerial);
		}
		
		System.out.println("\nNumber of Tamil serials in Jiohotstar:");
		System.out.println(tamilSerials.length);
		System.out.println("List of Tamil serials in Jiohotstar:");
		for(String tamilSerial : tamilSerials){
			System.out.println(tamilSerial);
		}
		
		System.out.println("\nNumber of Hindi movies in Jiohotstar:");
		System.out.println(hindiMovies.length);
		System.out.println("List of Hindi Movies available in Jiohotstar:");
		for(String hindiMovie : hindiMovies){
			System.out.println(hindiMovie);
		}
		
		System.out.println("\nNumber of English movies in Jiohotstar:");
		System.out.println(englishMovies.length);
		System.out.println("List of English Movies available in Jiohotstar:");
		for(String englishMovie : englishMovies){
			System.out.println(englishMovie);
		}
	}
}