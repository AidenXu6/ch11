public class Duration {
    private int hours, minutes, seconds;

    public Duration(int Hours, int Minutes, int Seconds) {
        hours += minutes / 60;
        minutes = minutes % 60;
        minutes+=seconds/60;
        seconds=seconds%60;
    }

    public boolean equals(Duration other) {}

    Duration(int totalSeconds) {
        while (hours != 0) {
            hours = hours - 1;
            totalSeconds += 3600;
        }
        while (minutes != 0) {
            minutes = minutes - 1;
            totalSeconds += 60;
        }
        return totalSeconds;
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

    public String toString() {
        return "Floor " + current + " of " + top;
    }
}
