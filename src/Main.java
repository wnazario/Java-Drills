public class Main {
    public static void main(String[] args) {
        int a = 1; // a has a value of 1; this will get incremented by +1 for each loop.
        System.out.println("a a^2 a^3");
        for(int index = 0; index < 4; index++){
            int a2 = a * a; //if a has a value of 2, this does 2 +2
            int a3 = a * a * a; //if a has a value of 2, this does 2 * 2 * 2

            System.out.println(a + " " + a2 + " " + a3);

            a = a + 1; //Increment 'a' for next loop iteration
        }//for
    }//main
}//class