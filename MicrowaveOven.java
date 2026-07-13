class MicrowaveOven{

    static boolean isOn;
    static int maxTemp = 10;
    static int currentTemp;
    static int minTemp;

    public static void onOrOff(){
        if(isOn == false){
            isOn = true;
            System.out.println("Microwave is On.." + isOn);
        } 
		else{
            isOn = false;
            System.out.println("Microwave is Off.." + isOn);
        }
    }

    public static void increaseTemp(){
        if(isOn == true){
            if(currentTemp < maxTemp){
                currentTemp = currentTemp + 1;
                System.out.println("The current temperature is " + currentTemp);
            }
			else{
                System.out.println("Maximum temperature reached");
            }
        } 
		else{
            System.out.println("Turn on the switch first\n");
        }
    }
	
	public static void decreaseTemp(){
        if(isOn == true){
            if(currentTemp > minTemp){
                currentTemp = currentTemp - 1;
                System.out.println("The current temperature is " + currentTemp);
            }
			else{
                System.out.println("Minimum temperature reached");
            }
        } 
		else{
            System.out.println("Turn on the switch first");
        }
    }
	
	public static void main(String temp[]){
		System.out.println("main started");
		
		System.out.println(isOn);
		
		onOrOff();
		System.out.println("Increase the temperature");
		increaseTemp();
		increaseTemp();
		increaseTemp();
		increaseTemp();
		increaseTemp();
		increaseTemp();
		increaseTemp();
		increaseTemp();
		increaseTemp();
		increaseTemp();
		increaseTemp();
		onOrOff();
		increaseTemp();
		
		onOrOff();
		System.out.println("Decrease the temperature");
		decreaseTemp();
		decreaseTemp();
		decreaseTemp();
		decreaseTemp();
		decreaseTemp();
		decreaseTemp();
		decreaseTemp();
		decreaseTemp();
		decreaseTemp();
		decreaseTemp();
		decreaseTemp();
		onOrOff();
		decreaseTemp();
		
		System.out.println("main ended");
	}
}