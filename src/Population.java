public class Population {
    //Assignment: Write a program that displays the population for each of the next 5 years.
    //Assume the current population is 312,032,486 and one year has 365 days.
    public static void main(String[] args){
        // Declare mins per day
        double minsPerDay = 1440.0;

        //Calculate population changes per minute
        double deathsPerMin = (60.0/13.0);
        double birthsPerMin = (60.0/7.0);
        double immPerMin = (60.0/45.0);

        //Calculate population changes per day
        double deathsPerDay = deathsPerMin * minsPerDay;
        double birthsPerDay = birthsPerMin * minsPerDay;
        double immPerDay = immPerMin * minsPerDay;

        //Calculate population changes per year
        double daysPerYear = 365.0;
        double birthsPerYear = birthsPerDay * daysPerYear;
        double deathsPerYear = deathsPerDay * daysPerYear;
        double immPerYear = immPerDay * daysPerYear;

        //Declare current population
        double currentPop = 312032486.0;

        //Iterate for 5 years
        for (int index = 0; index < 5; index++){
            currentPop = currentPop + birthsPerYear + immPerYear - deathsPerYear;
            System.out.println("Year " + index + " population is " + (int)currentPop);
        }
    }
}
