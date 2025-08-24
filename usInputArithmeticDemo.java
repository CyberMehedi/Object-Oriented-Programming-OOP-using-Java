import java.util.Scanner;
class usInputArithmeticDemo{
public static void main(String[]args){

int num1, num2, result, result2, result3; 
int result4, result5;

Scanner input = new Scanner(System.in);
System.out.print("Enter a number: ");
num1 = input.nextInt();
System.out.print("Enter a number: ");
num2 = input.nextInt();







result  = num1+num2;
result2 = num1-num2;
result3 = num1*num2;
result4 = num1/num2;
result5 = num1 % num2;

System.out.println("Sum of result   = "+result);
System.out.println("Sum of result2  = "+result2);
System.out.println("Sum of result3  = "+result3);
System.out.println("Sum of result4  = "+result4);
System.out.println("Sum of result5  = "+result5);

}
}