/* Print some of all numbers from m-n */

import java.util.Scanner;
public class printSum2 {
public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.print("Enter starting number: ");
int m = input.nextInt();
System.out.print("Enter ending number: ");
int n = input.nextInt();
int sum = 0;
        
for(int i=m;i<=n;i++)
{
sum=sum+i;
}
System.out.println("Sum of all numbers from m to n: "+sum);
}
    
}