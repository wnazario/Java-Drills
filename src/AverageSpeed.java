public class AverageSpeed {
    /*Assume a runner runs 24 miles in 1 hour, 40 minutes, and 35 seconds.
    * Write a program that displays the average speed in kilometers per hour.
    * 1 mile is 1.6 km.*/
    public static void main(String[] args){
        double secondsTotal = 2400.0 +35.0 + 3600.0;
        double kmTotal = 1.6 * 24;
        double hours = secondsTotal / 3600.0;
        double kmPerHour = kmTotal / hours;
        System.out.println("km per hour is " + kmPerHour);
    }
}
