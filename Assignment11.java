/* Find Factorial of n*/
import java.util.Scanner;
class Assignment11{
public static void main(String[]args){

Scanner input = new Scanner(System.in);
int num,fact = 1;
System.out.println("enter any number:");
num = input.nextInt();
for(int i=1; i<=num; i++){
fact=fact*i;
      
}
System.out.println("Factorial number of N is: "+fact);

}
}