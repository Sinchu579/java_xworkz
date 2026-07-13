class Television{

    static boolean isOn;
    static int maxVolume = 10;
    static int currentVolume;
    static int minVolume;

    public static void onOrOff(){
        if(isOn == false){
            isOn = true;
            System.out.println("TV is turned On.." + isOn);
        }
		else{
            isOn = false;
            System.out.println("TV is turned Off.."+ isOn);
        }
    }

    public static void increaseVolume(){
        if(isOn == true){
            if(currentVolume < maxVolume){
                currentVolume = currentVolume + 1;
                System.out.println("The current volume is " + currentVolume);
            } 
			else{
                System.out.println("Maximum volume reached");
            }
        } 
		else{
            System.out.println("Turn on the TV first\n");
        }
    }
	
	public static void decreaceVolume(){
        if(isOn == true){
            if(currentVolume > minVolume){
                currentVolume = currentVolume - 1;
                System.out.println("The current volume is " + currentVolume);
            } 
			else{
                System.out.println("Minimum volume reached");
            }
        } 
		else{
            System.out.println("Turn on the TV first");
        }
    }
	
	public static void main(String screen[]){
		System.out.println("main started");
		
		System.out.println(isOn);
		
		onOrOff();
		System.out.println("Increase the volume");
		increaseVolume();
		increaseVolume();
		increaseVolume();
		increaseVolume();
		increaseVolume();
		onOrOff();
		increaseVolume();
		
		onOrOff();
		System.out.println("Decrease the volume");
		decreaceVolume();
		decreaceVolume();
		decreaceVolume();
		decreaceVolume();
		decreaceVolume();
		onOrOff();
		decreaceVolume();
		
		System.out.println("main ended");
	}
}