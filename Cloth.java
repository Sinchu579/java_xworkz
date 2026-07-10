class Cloth{
	
	public static char getSize(){
		return 'M';
	}
	
	public static String getBrandName(){
		String brand = "Nike";
		System.out.println(brand);
		return brand;
	}
	
	public static void main(String shop[]){
		
		char size = getSize();
		System.out.println(size);
		
		String brandName = getBrandName();
		System.out.println(brandName);
	}

}6