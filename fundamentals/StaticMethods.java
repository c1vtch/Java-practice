public class StaticMethods {
    public static void main(String args[]) {
        int num1 = 15;
        int num2 = 20;

        int result = sumTwoNumbers(num1, num2);
        System.out.println(result);

        message("Alex");
    }

    public static int sumTwoNumbers(int a, int b){
        int result = a + b;
        return result;
    }

    public static void message(String name){
        System.out.println("Hello " + name + " how are you");
    }
}
