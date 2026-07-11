/**
 * Hey there!
 * here is a simple exercise to get started with java - making a simple calendar
 * using java.util.Date
 *
 * Martina Bleta
 */


import java.util.Date;



public class CalendarUsingDate {
    public static void main(String[] args) {

        Date today= new Date(); //in this step we are creating an object of the type "Date"

        System.out.println("Day:" + today.getDate());
        System.out.println("Month:" + today.getMonth());
        System.out.println("Year:" + today.getYear());
        System.out.println("Hour:" + today.getHours());
        System.out.println("Minute:" + today.getMinutes());





    }


}


