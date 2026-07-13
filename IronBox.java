class IronBox{

    static boolean isOn;
    static int maxHeat = 5;
    static int currentHeat;
    static int minHeat;

    public static void onOrOff(){
        if(isOn == false){
            isOn = true;
            System.out.println("Iron Box is in On");
        } 
		else{
            isOn = false;
            System.out.println("Iron Box is in Off");
        }
    }

    public static void increaseHeat(){
        if(isOn == true){
            if (currentHeat < maxHeat) {
                currentHeat = currentHeat + 1;
                System.out.println("The current heating level is " + currentHeat);
            } 
			else{
                System.out.println("Maximum heat reached");
            }
        } 
		else{
            System.out.println("Turn on the switch first\n");
        }
    }

    public static void decreaseHeat(){
        if(isOn == true){
            if(currentHeat > minHeat){
                currentHeat = currentHeat - 1;
                System.out.println("The current heating level is " + currentHeat);
            } 
			else{
                System.out.println("Minimum heat reached");
            }
        } 
		else{
            System.out.println("Turn on the switch first");
        }
    }
	
	public static void main(String heat[]){
		System.out.println("main started");
		
		System.out.println(isOn);
		
		onOrOff();
		System.out.println("Increase the heat");
		increaseHeat();
		increaseHeat();
		increaseHeat();
		onOrOff();
		increaseHeat();
		
		onOrOff();
		System.out.println("Decr ease the heat");
		decreaseHeat();
		decreaseHeat();
		decreaseHeat();
		onOrOff();
		decreaseHeat();
		
		System.out.println("main ended");
	}
}