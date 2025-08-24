import java.util.Scanner;
class InputBirds{
public static void main(String [] args){

Scanner input = new Scanner(System.in);
 String name1, name2, name3;


System.out.print("Enter First Bird Name : ");
name1 = input.nextLine();
System.out.println("First Bird Name is = "+name1);
System.out.print("Enter Second Bird Name : ");
name2 = input.nextLine();
System.out.println("Second Bird Name is = "+name2);
System.out.print("Enter Third Bird Name : ");
name3 = input.nextLine();
System.out.println("Third Bird Name is = "+name3);


}
}