class ShoeCleanGel{
	
	static double price;
	static String brand;
	static String dateFirstAvailable;
	static String asin;
	static long modelNumber;
	static String countryOfOrigin;
	static String department;
	static String manufacturerInfo;
	static int weightIng;
	static String dimensionsIncm;
	static String genericName;
	static String instructions;
		
	public static void main(String product[]){
		
		price = 245;
		dateFirstAvailable = "10 February 2021";
		asin = "B08WCTDB3Y";
		modelNumber = 1415300;
	    countryOfOrigin = "India";
		department = "mens";
		manufacturerInfo = "M V SHOE CARE PVT LTD, A-13,SECTOR-59,NOIDA,UTTAR PRADESH-201301, M V SHOE CARE PVT LTD, A-13,SECTOR-59,NOIDA,UTTAR PRADESH-201301, CONTACT: +91-120-429-9685";
		weightIng = 80;
		dimensionsIncm = "6 x 6 x 5";
		genericName = "Shoe Polish";
		instructions = "Apply a thin layer of the gel on the shoes, then wipe clean with a cloth";
		
		System.out.println("Price of the product is " + price);
		System.out.println("Date when the product was first available is " + dateFirstAvailable);
		System.out.println("ASIN of the product is " + asin);
		System.out.println("Model number of the product is " + modelNumber);
		System.out.println("Country of origin is " + countryOfOrigin);
		System.out.println("Department is " + department);
		System.out.println("Manufacturer information is " + manufacturerInfo);
		System.out.println("Weight of the product is " + weightIng + " grams");
		System.out.println("Dimensions of the product are " + dimensionsIncm + " cm");
		System.out.println("Generic name of the product is " + genericName);
		System.out.println("Instructions for using the product are: " + instructions);
		
		price = 187;
		brand = "ZPCCOT";
		dateFirstAvailable = "14 April 2026";
		asin = "B0GX6MDYZF";
		modelNumber = 1415300;
		countryOfOrigin = "China";
		department = "mens";
		manufacturerInfo = "ZPCCOT - ZPCCOT2803@GMAIL.COM - GUJARAT";
		weightIng = 260;
		dimensionsIncm = "10 x 7 x 4.5 cm";
		genericName = "White Shoe Cleaning Cream";
		instructions = "Wipe the shoe with a towel, dip an appropriate amount of cleaning cream with a sponge";
		
		System.out.println("\nThe new product details are");
		System.out.println("Price of the product is " + price);
		System.out.println("Brand of the gloves is " + brand);
		System.out.println("Date when the product was first available is " + dateFirstAvailable);
		System.out.println("ASIN of the product is " + asin);
		System.out.println("Model number of the product is " + modelNumber);
		System.out.println("Country of origin is " + countryOfOrigin);
		System.out.println("Department is " + department);
		System.out.println("Manufacturer information is " + manufacturerInfo);
		System.out.println("Weight of the product is " + weightIng + " grams");
		System.out.println("Dimensions of the product are " + dimensionsIncm + " cm");
		System.out.println("Generic name of the product is " + genericName);
		System.out.println("Instructions for using the product are: " + instructions);
	}

}