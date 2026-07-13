class WashingMachine{

    static boolean isOn;
    static int maxLevel = 5;
    static int currentLevel;
    static int minLevel;

    public static void onOrOff(){
        if(isOn == false){
            isOn = true;
            System.out.println("Washing Machine is turned On");
        } 
		else{
            isOn = false;
            System.out.println("Washing Machine is turned Off");
        }
    }

    public static void increaseLevel(){
        if(isOn == true){
            if(currentLevel < maxLevel){
                currentLevel = currentLevel + 1;
                System.out.println("The current level is " + currentLevel);
            } 
			else{
                System.out.println("Maximum level reached");
            }
        } 
		else{
            System.out.println("Turn on the machine first\n");
        }
    }
	
	public static void decreaseLevel(){
        if(isOn == true){
            if(currentLevel > minLevel){
                currentLevel = currentLevel - 1;
                System.out.println("The current level is " + currentLevel);
            } 
			else{
                System.out.println("Minimum level reached");
            }
        } 
		else{
            System.out.println("Turn on the machine first");
        }
    }
	
	public static void main(String wash[]){
		System.out.println("main started");
		
		System.out.println(isOn);
		onOrOff();
		System.out.println("Increasing the level");
		increaseLevel();
		increaseLevel();
		increaseLevel();
		increaseLevel();
		increaseLevel();
		increaseLevel();
		onOrOff();
		increaseLevel();
		
		onOrOff();
		System.out.println("Decreasing the level");
		decreaseLevel();
		decreaseLevel();
		decreaseLevel();
		decreaseLevel();
		decreaseLevel();
		onOrOff();
		decreaseLevel();
		
		System.out.println("main ended");
	}
}