import java.util.Scanner;

public class FibonacciAssignment13 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int num, i, first=0, second=1, fibo=0;
        System.out.print("which Fibonacci number do you want: ");
        num = in.nextInt();
        //in.close();
        for(i=3; i<=num; i++){ 
        fibo= first+ second;
        first = second;
        second = fibo;
         }
        System.out.println("Your "+num+"th Fibonaki  number is: "+fibo);


    }
}