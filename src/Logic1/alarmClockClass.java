package Logic1;

public class alarmClockClass {

    // Given days a represented using numbers, 0 for sunday, 6 for saturday
    // alarm clock rings at 7 normally on weekdays unless it is vacation
    // vacation the clock rings at 10 or the weekend where clock is "off"
    // return the time as a string for the alarm clock to ring
    public String alarmClock(int day, boolean vacation) {
        if (vacation && (day == 0 || day == 6)) {
            return "off";
        }
        if(vacation) {
            return "10:00";
        }
        if(day == 0 || day == 6) {
            return "10:00";
        }
        else {
            return "7:00";
        }
    }
}
