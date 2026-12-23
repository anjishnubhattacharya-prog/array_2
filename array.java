
import java.util.Scanner;

class RecursionDemo
{
    // Recursive method to calculate factorial
    int factorial(int n)
    {
        if (n == 0 || n == 1)
        {
            return 1; // Base case
        }
        else
        {
            return n * factorial(n - 1); // Recursive call
        }
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        RecursionDemo obj = new RecursionDemo();

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int result = obj.factorial(num);

        System.out.println("Factorial of " + num + " = " + result);
    }
}
