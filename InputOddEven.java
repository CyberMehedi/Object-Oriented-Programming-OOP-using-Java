import java.util.Scanner;
class InputOddEven{
public static void main(String [] args){

Scanner input = new Scanner(System.in);
int name1, name2, number;
String Cond;
System.out.print("Enter any number : ");
number = input.nextInt();
Cond = ((number % 2) == 0)?"Even":"Odd"; 
System.out.println("The number is = "+Cond);
}
}
