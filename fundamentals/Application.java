import classes.ArithmeticFunctions;
import java.util.Date;

public class Application {
    public static void main(String args[]){
        double num1= 23.5;
        double num2 = 34.6;
        double sumResult = ArithmeticFunctions.sumTwoNumbers(num1, num2);
    
        System.out.println(sumResult);

        Date currentDate = new Date();

        System.out.println(currentDate);
    }

}
