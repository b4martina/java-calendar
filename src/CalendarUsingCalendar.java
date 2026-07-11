/**
 * Hey there!
 * here is a simple exercise to get started with java - making a simple calendar
 * using java.util.Calendar
 *
 * Martina Bleta
 */
import java.util.Calendar;

public class CalendarUsingCalendar {
public static void main (String[]args){

    Calendar cal=Calendar.getInstance(); //in this step we are creating an object of the type "Calendar"

    System.out.println("Day:"+cal.get(Calendar.DAY_OF_MONTH));
    System.out.println("Month:"+ cal.get(Calendar.MONTH));
    System.out.println("Year: "+ cal.get(Calendar.YEAR));
    System.out.println("Hour:"+cal.get(Calendar.HOUR_OF_DAY));
    System.out.println("Minute:"+cal.get(Calendar.MINUTE));


}
}
