class NammaMetro{
	
	public static void main(String metro[]){
		
		String purpleLine[] = {"Whitefield", "Hopefarm ChannaSandra", "Kadugodi Tree Park", "Pattandur Agrahara", "Sri Sathya Sai Hospital",
							   "Nallurhalli", "Kundalahalli", "Seetharampalya", "Hoodi", "Garudacharpalya", "Singayyanapalya",
							   "Krishnarajapura", "Benniganahalli", "Baiyappanahalli", "Swami Vivekananda Road", "Indiranagar",
							   "Halasuru", "Trinity", "Mahathma Gandhi Road", "Cubbon Park", "Dr.B.R. Ambedkar Station,Vidhana Soudha",
							   "Sir M.Visvesvaraya Station, Central College", "Nadaprabhu Kempegowda Station, Majestic", 
							   "Krantivira Sangolli Rayanna Railway Station", "Magadi Road", "Sri Balagangadharanatha Swamiji Station, Hosalli",
							   "Vijayanagar", "Attiguppe", "Deepanjali Nagar", "Mysuru Road", "Pantharapalya-Nayandahalli", 
							   "Rajarajeshwari Nagar", "Jnanabharathi", "Pattanagere", "Kengeri Bus Terminal", "Kengeri", "Challaghatta"};
							   
		String greenLine[] = {"Madavara", "Chikkabidarakallu", "Manjunath Nagar", "Nagasandra", "Dasarahalli", "Jalahalli", 
							  "Peenya Industry", "Peenya", "Goraguntepalya", "Yeshwanthpur", "Sandal Soap Factory", "Mahalakshmi",
							  "Rajajinagar", "Mahakavi Kuvempu Road", "Srirampura", "Mantri Square Sampige Road", 
							  "Nadaprabhu Kempegowda Station Majestic", "Chickpete", "Krishna Rajendra Market", "National College",
							  "Lalbagh", "South End Circle", "Jayanagar", "Rashtreeya Vidyalaya Road", "Banashankari", "Jaya Prakash Nagar",
							  "Yelachenahalli", "Konanakunte Cross", "Doddakallasandra", "Vajarahalli", "Thalaghattapura", "Silk Institute"};
							  
		String yellowLine[] = {"Rashtreeya Vidyalaya Road", "Ragigudda", "Jayadeva Hospital", "BTM Layout", "Central Silk Board", 
							   "Bommanahalli", "Hongasandra", "Kudlu Gate", "Singasandra", "Hosa Road", "Beratena Agrahara",
							   "Electronic City", "Infosys Foundation Konappana Agrahara", "Huskur Road", "Biocon Hebbagodi",
							   "Delta Electronics Bommasandra"};

	    String orangeLine[] = {"Kempapura", "Hebbala", "NagaShettyhalli", "BEL Circle", "Muthyalanagar", "Peenya", "Kanteerava Nagar",
							   "Greedom Fighters Colony", "Prem Nagar", "Sumanahalli Cross", "Nagarbhavi BDA Complex", "Papireddy Palya",
							   "Vinayaka Layout", "Nagarabhavi Circle", "Mysuru Road", "Dwaraka Nagar", "Hosakerehalli", "Kamakya Bus Depot",
							   "Kadirenalli", "Jaya Prakash Nagar 5th Phase", "Jaya Prakash Nagar 4th Phase"};
							   
	    String blueLine[] = {"Central Silk Board", "HSR Layout", "Agara", "Ibbaluru", "Prestige Bellandur", "Embassy TechVillage Devarabeesanahalli",
		                     "Kadubeesanahalli", "Marathahalli", "ISRO", "Doddanekundi", "Bagmane Developers-DRDO Sports Complex",
							 "Saraswathi Nagar", "Krishnarajpura", "Kasturi Nagar", "Horamavu", "HRBR Layout", "Kalyan Nagar",
							 "HBR Layout", "Nagawara", "Veerannapalya", "Kempapura", "Hebbal", "Kodigehalli", "Jakkur Cross",
							 "Yelahanka", "Begalur Cross", "Doddajala", "Airport City", "KIAL Terminals"};
		
		String pinkLine[] = {"Kalena Agrahara", "Hulimavu", "IIMB", "Jayaprakash Nagar 4th Phase", "Jayadeva Hospital", 
		                     "Tavarekere", "Dairy Circle", "Lakkasandra", "Langford Town", "National Military School", "Mahathma Gandhi Road",
							 "Shivajinagar", "Cantonment Railway Station", "Pottery Town", "Tannery Road", "Venkateshpura", 
							 "Kadugundanahalli", "Nagawara"};
		
		String greyLine[] = {"Hosahalli", "KHB Colony", "Vinayaka Nagar", "Sumanahalli Cross", "Sunkadakatte", "Herohalli",
							 "Byadarahalli", "Forest Gate", "Kadabagere"};
		
		String redLine[] = {"Hebbal", "Ganganagar", "Mekhri Circle", "Palace Guttahalli", "Bengaluru Golf Course", "Basaveshwara Circle",
							"Sir M. Visvesvaraya Station, Central College", "Town Hall", "Shanthinagar", "NIMHANS", "Dairy Circle",
							"Koramangala 2nd Block", "Koramangala 3rd Block", "Jakkasandra", "Agara", "Ibbaluru", "Bellanduru Gate",
							"Kaikondrahalli", "Doddakanneli", "Carmelaram", "Ambedkar Nagar", "Kodathi Circle", "Muthanalluru Cross",
							"Dommasandra", "Somapura", "Kada Agrahara Road", "Sarjapura"};
							
		System.out.println("List of stations on the purple line are:");
		for(String purpleStations : purpleLine){
			System.out.println(purpleStations);
		}
		System.out.println("\nList of stations on the green line are:");
		for(String greenStations : greenLine){
			System.out.println(greenStations);
		}
		
		System.out.println("\nList of stations on the yellow line are:");
		for(String yellowStations : yellowLine){
			System.out.println(yellowStations);
		}
		
		System.out.println("\nList of stations on the orange line are:");
		for(String orangeStations : orangeLine){
			System.out.println(orangeStations);
		}
		
		System.out.println("\nList of stations on the blue line are:");
		for(String blueStations : blueLine){
			System.out.println(blueStations);
		}
		
		System.out.println("\nList of stations on the pink line are:");
		for(String pinkStations : pinkLine){
			System.out.println(pinkStations);
		}
		
		System.out.println("\nList of stations on the grey line are:");
		for(String greyStations : greyLine){
			System.out.println(greyStations);
		}
		
		System.out.println("\nList of stations on the red line are:");
		for(String redStations : redLine){
			System.out.println(redStations);
		}
	}
}