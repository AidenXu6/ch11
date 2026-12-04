public class Duration {
    private int hours, minutes, seconds,totalSeconds;

    public Duration(int Hours, int Minutes, int Seconds) {
      Hours=Hours*3600;
      Minutes=Minutes*60;
      Seconds +=Hours+Minutes;
      totalSeconds = Seconds;
      
      
        hours =Seconds / 3600;
        minutes = Seconds%3600/60;
        seconds=Seconds%60;
    }

    public boolean equals(Duration other) {
		if (other.getTotalSeconds()==this.getTotalSeconds()){
			return true;
		}else{
			return false;
		}
		}

    Duration(int s) {
		totalSeconds = s;
      hours=s/3600;
      minutes=s%3600/60;
      seconds=s%60;   
    }
    
    public void increment (int secs){
		this.totalSeconds+=secs;
		      hours=totalSeconds/3600;
      minutes=totalSeconds%3600/60;
      seconds=totalSeconds%60; 
	}
	
	Duration add(Duration other){
	Duration added=new Duration(0,0,this.getTotalSeconds()+other.getTotalSeconds());
	return added;
	}
    public int getMinutes() {
        return minutes;
    }

    public int getHours() {
        return hours;
    }
    public int getSeconds() {
        return seconds;
    }
    
        public int getTotalSeconds() {
        return totalSeconds;
    }

    public String toString() {
		if (minutes>10&&seconds>10){
      return hours+":"+minutes+":"+seconds;
  }else if (minutes<10&&seconds>10){
	   return hours+":0"+minutes+":"+seconds;
  }else if (minutes<10&&seconds<10){
	  return hours+":0"+minutes+":0"+seconds;
  }else{
	return hours+":"+minutes+":0"+seconds;  
  }
    }
}
