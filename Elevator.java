public class Elevator {
    private int current, top,travelled;
    private String name;
    
    public Elevator(int topFloor){
	top = topFloor;
    current=1;
    travelled=0;
    }
    

    
    public boolean goTo(int floor){
		if (floor>=1&&floor<=top&&floor!=current){
			
		travelled=travelled+Math.abs(current-floor);
		current=floor;
		return true;
		
		}else{
			return false;
		}
	}
    

    
    
        public int getCurrentFloor(){
    return current;
    }
    
        public int getFloorsTravelled(){
    return travelled;
    }
    
   public String toString(){
	   return "Floor "+current+" of "+top;
   } 
    
    
    
}
