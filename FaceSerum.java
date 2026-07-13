class FaceSerum{
	
	static double price;
	static String dimensionInCm ;
	static int weightInGrams ;
	static String availableFrom ;
	static String skinType ;
	static String benefits ;
	static String usesFor;
	static String scent;
	static String itemForm;
	static String brand;
	static int nuOfItems;
	static String modelNo;
	static String manufacturerInfo;
	static String itemType;
	static String countryOfOrigin;
	static String asin;
		
	public static void main(String product[]){
		
		price = 3300;
		dimensionInCm = "3.55 x 5.5 x 10.9";
		weightInGrams = 30;
		skinType = "All, Sensitive";
		benefits = "All, Dark Spot Correction, Even Toning";
		usesFor = "Face";
		scent = "Unscented";
		itemForm	= "Drop";
		brand = "La Roche-Posay";
		nuOfItems = 1;
		modelNo = "LRMBSR30";
		manufacturerInfo = "La Roche-Posay Laboratoire Dermatologique, La Roche-Posay Laboratoire Dermatologique CAI 86270 La Roche-Posay, France";
		itemType = "Serum";
		countryOfOrigin = "France";
		asin = "B0CM4B43DZ";
		
		System.out.println("Price of the serum is " + price);
		System.out.println("Brand of the product is " + brand);
		System.out.println("Dimensions of the product are " + dimensionInCm + " cm");
		System.out.println("Weight of the product is " + weightInGrams + " grams");
		System.out.println("Suitable skin type is " + skinType);
		System.out.println("Benefits of the product include " + benefits);
		System.out.println("Product is used for " + usesFor);
		System.out.println("Scent of the product is " + scent);
		System.out.println("Item form of the product is " + itemForm);
		System.out.println("Number of items included is " + nuOfItems);
		System.out.println("Model number of the product is " + modelNo);
		System.out.println("Manufacturer of the product is " + manufacturerInfo);
		System.out.println("Item type is " + itemType);
		System.out.println("Country of origin is " + countryOfOrigin);
		System.out.println("ASIN of the product is " + asin);
		
		price = 458;
		weightInGrams = 30;
		skinType = "All";
		benefits = "Dark Spot Correction";
		usesFor = "Face";
		scent = "Unscented";
		itemForm	= "Drop";
		brand = "The Derma Co";
		dimensionInCm = "10 x 5.5 x 7.5";
		nuOfItems = 1;
		modelNo = "8906087776604";
		manufacturerInfo = "NG Electro Products Pvt. Ltd., Unit-II, Plot No. 36, HIMUDA Industrial Area, Phase-IV, Village Bhatolikalan, Tehsil Baddi, Distt. Solan (H.P.)-173205, M. : HIM/COS/18/266";
		itemType = "Face Serum";
		asin = "B0CM4B43DZ";
		
		System.out.println("\nThe new product details are");
		System.out.println("Price of the serum is " + price);
		System.out.println("Brand of the product is " + brand);
		System.out.println("Weight of the product is " + weightInGrams + " grams");
		System.out.println("Suitable skin type is " + skinType);
		System.out.println("Benefits of the product include " + benefits);
		System.out.println("Product is used for " + usesFor);
		System.out.println("Scent of the product is " + scent);
		System.out.println("Item form of the product is " + itemForm);
		System.out.println("Dimensions of the product are " + dimensionInCm + " cm");
		System.out.println("Number of items included is " + nuOfItems);
		System.out.println("Model number of the product is " + modelNo);
		System.out.println("Manufacturer of the product is " + manufacturerInfo);
		System.out.println("Item type is " + itemType);
		System.out.println("ASIN of the product is " + asin);
	}
}