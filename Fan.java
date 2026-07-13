class Fan{

    static boolean isOn;
    static int maxSpeed = 5;
    static int currentSpeed;
    static int minSpeed;

    public static void onOrOff(){
        if(isOn == false){
            isOn = true;
            System.out.println("Fan is turned On");
        } 
		else{
            isOn = false;
            System.out.println("Fan is turned Off");
        }
    }

    public static void increaseSpeed(){
        if(isOn == true){
            if(currentSpeed < maxSpeed){
                currentSpeed = currentSpeed + 1;
                System.out.println("The current speed is " + currentSpeed);
            } 
			else{
                System.out.println("Maximum speed reached");
            }
        } 
		else{
            System.out.println("Turn on the fan first\n");
        }
    }
	
	public static void decreaseSpeed(){
        if(isOn == true){
            if(currentSpeed > minSpeed){
                currentSpeed = currentSpeed - 1;
                System.out.println("The current speed is " + currentSpeed);
            } 
			else{
                System.out.println("Maximum speed reached");
            }
        } 
		else{
            System.out.println("Turn on the fan first");
        }
    }
	
	public static void main(String fan[]){
	    System.out.println("main started");
		
		System.out.println(isOn);
		
		onOrOff();
		System.out.println("Increase the speed");
		increaseSpeed();
		increaseSpeed();
		increaseSpeed();
		increaseSpeed();
		increaseSpeed();
		increaseSpeed();
		onOrOff();
		increaseSpeed();
		
		onOrOff();
		System.out.println("Decrease speed");
		decreaseSpeed();
		decreaseSpeed();
		decreaseSpeed();
		decreaseSpeed();
		decreaseSpeed();
		onOrOff();
		decreaseSpeed();
		
		System.out.println("main ended");
	}
}