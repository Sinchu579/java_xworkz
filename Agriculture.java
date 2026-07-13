class Agriculture{
	
	public static void main(String tool[]){
		
		String farmingTools[] = {"Plough", "Cultivator", "Rotavator", "Harrow", "Seed Drill", "Dibbler", "Trasplanter",
							     "Hoe", "Sprayer", "Pruning Shears", "Rake", "Sickle", "Combine Harvester", "Reaper",
								 "Wheelbarrow", "Earth Auger"}; 
								 
		System.out.println("List farming tools used for agriculture:");
		for(String farmingTool : farmingTools){
			System.out.println(farmingTool);
		}
	}
}