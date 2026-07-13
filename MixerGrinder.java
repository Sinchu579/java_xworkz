class MixerGrinder{

    static boolean isOn;
    static int maxSpeed = 3;
    static int currentSpeed;
    static int minSpeed;

    public static void onOrOff(){
        if(isOn == false){
            isOn = true;
            System.out.println("Mixer Grinder is On.." + isOn);
        } 
		else{
            isOn = false;
            System.out.println("Mixer Grinder is Off.." + isOn);
        }
    }

    public static void increaseSpeed(){
        if(isOn == true){
            if(currentSpeed < maxSpeed){
                currentSpeed = currentSpeed + 1;
                System.out.println("The current speed is " + currentSpeed);
            } 
			else{
                System.out.println("You reached the speed limit");
            }
        } 
		else{
            System.out.println("Turn on the switch first\n");
        }
    }
	
	 public static void decreaseSpeed(){
        if(isOn == true){
            if(currentSpeed > minSpeed){
                currentSpeed = currentSpeed - 1;
                System.out.println("The current speed is " + currentSpeed);
            } 
			else{
                System.out.println("You reached the speed limit");
            }
        } 
		else{
            System.out.println("Turn on the switch first\n");
        }
    }
	
	public static  void main(String sound[]){
		
		System.out.println("main started");
		
		System.out.println(isOn);
		
		onOrOff();
		System.out.println("Increase the speed");
		increaseSpeed();
		increaseSpeed();
		increaseSpeed();
		increaseSpeed();
		onOrOff();
		increaseSpeed();
		
		onOrOff();
		System.out.println("Decrease the speed");
		decreaseSpeed();
		decreaseSpeed();
		decreaseSpeed();
		decreaseSpeed();
		onOrOff();
		decreaseSpeed();
		
		System.out.println("main ended");
	}
}