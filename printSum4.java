/* Print some of all odd numbers from m-n */

import java.util.Scanner;
public class printSum4 {
public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.println("Enter starting number: ");
int m = input.nextInt();
System.out.println("Enter ending number: ");
int n = input.nextInt();
int sum = 0;
        
for(int i=m;i<=n;i++)
{
if(i%2!=0)
{
sum+=i;
}
}
System.out.println("Sum of odd numbers from m to n: "+sum);
}
    
}