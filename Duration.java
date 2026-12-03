public class Duration {
    private int hours, minutes, seconds, totalSeconds;

    public Duration(int Hours, int Minutes, int Seconds) {
        hours += minutes / 60;
        minutes = minutes % 60;
        minutes+=seconds/60;
        seconds=seconds%60;
    }

    public boolean equals(Duration other) {
		if (other.getTotalSeconds()==this.getTotalSeconds()){
			return true;
		}else{
			return false;
		}
		}

    Duration(int totalSeconds) {
      hours=totalSeconds/3600;
      minutes=totalSeconds%60/60;
      seconds=totalSeconds%60;   
    }
    
    public void increment (int secs){
		this.totalSeconds+=secs;
		      hours=totalSeconds/3600;
      minutes=totalSeconds%60/60;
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
      return hours+":"+minutes+":"+seconds;
    }
}
