class Refrigerator{

    static boolean isOn;
    static int maxCool = 5;
    static int currentCool;
    static int minCool;

    public static void onOrOff(){
        if(isOn == false){
            isOn = true;
            System.out.println("Refrigerator is turned On");
        } 
		else{
            isOn = false;
            System.out.println("Refrigerator is turned Off");
        }
    }

    public static void increaseCooling(){
        if(isOn == true){
            if(currentCool < maxCool){
                currentCool = currentCool + 1;
                System.out.println("The current cooling point is " + currentCool);
            } 
			else{
                System.out.println("Maximum cooling point reached");
            }
        } 
		else {
            System.out.println("Turn on the refrigerator first\n");
        }
    }
	
	public static void decreaseCooling(){
        if(isOn == true){
            if(currentCool > minCool){
                currentCool = currentCool - 1;
                System.out.println("The current cooling point is " + currentCool);
            } 
			else{
                System.out.println("Minimum cooling point reached");
            }
        } 
		else{
            System.out.println("Turn on the refrigerator first");
        }
    }
	
	public static void main(String cool[]){
		System.out.println("main started");
		
		System.out.println(isOn);
		
		onOrOff();
		System.out.println("Increase the cooling point");
		increaseCooling();
		increaseCooling();
		increaseCooling();
		increaseCooling();
		increaseCooling();
		increaseCooling();
		onOrOff();
		increaseCooling();
		
		onOrOff();
		System.out.println("Decrease the cooling point");
		decreaseCooling();
		decreaseCooling();
		decreaseCooling();
		decreaseCooling();
		decreaseCooling();
		decreaseCooling();
		onOrOff();
		decreaseCooling();
		
		System.out.println("main ended");
	}
}