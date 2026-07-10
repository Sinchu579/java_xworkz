class HeadSet{
	
	static boolean isConnected;
	static int maxVolume = 7;
	static int currentVolume;
	static int minVolume;
	
	public static void onOrOff(){
		
		if(isConnected == false){
			isConnected = true;
			System.out.println("Headset is connected");
		}
		else{
			isConnected = false;
			System.out.println("Headset is disconnected");
		}
	}
	
	public static void increaseVolume(){
		if(isConnected == true){
			
			if(currentVolume < maxVolume){
				currentVolume = currentVolume + 1;
				System.out.println("The current volume is " + currentVolume);
			}
			else{
				System.out.println("Max volume reached");
			}
		}
		else{
			System.out.println("Please connect your headset");
		}
	}
	
	public static void decreaseVolume(){
		if(isConnected == true){
			
			if(currentVolume > minVolume){
				currentVolume = currentVolume - 1;
				System.out.println("The current volume is " + currentVolume);
			}
			else{
				System.out.println("Min volume reached");
			}
		}
		else{
			System.out.println("Please connect your headset");
		}
	}
	
	public static  void main(String sound[]){
		
		System.out.println("main started");
		
		System.out.println(isConnected);
		onOrOff();
		increaseVolume();
		increaseVolume();
		increaseVolume();
		increaseVolume();
		onOrOff();
		increaseVolume();
		
		onOrOff();
		decreaseVolume();
		
		onOrOff();
		decreaseVolume();
		
		System.out.println("main ended");
	}
}