
public class Main {

// varargs = allow a method to accept a varying # of arguments
//            makes methods more flexible,no need for overloaded methods
//            java will pack the arguments into an array
//            (elippis)




    public static void main(String[] args){

   System.out.println(average(1, 2, 3, 5));

    }

    static double average(double... numbers){

        double sum = 0;

        for(double number: numbers){

            sum = sum + number;
        }

        return sum / numbers.length;
    }
}
