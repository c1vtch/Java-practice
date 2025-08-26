

public class Conditionals {
    public static void main(String args []){
        /*
        Gerarchy
          ()
          * /
          + -
          > >= < <= == !=
          &&
          ||
          =
         */

         double grade = 10.0;
         if(grade >= 8.0){
            System.out.println("You passed");
            if(grade == 10.0){
                System.out.println("you got the best grade possible");
            }
         }else{
            System.out.println("You didn't pass :(");
         }

         String nameA = new String("Alex");
         String nameB = new String("Alex");

         boolean result = nameA.equals(nameB); // checks for equality 

         
         System.out.println(nameA);
         System.out.println(nameB);
         System.out.println(result);

    }
}
