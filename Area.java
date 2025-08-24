
import java.util.Scanner;
class Area{
public static void main(String[]args){

Area value= new Area();
double rectangle =value.returnArea();
System.out.print("The length and breadth of rectangle is:  " +rectangle);


}

public double returnArea(){

Scanner input = new Scanner(System.in);

System.out.print("Enter the length of the rectangle: ");
double length = input.nextDouble();

System.out.print("Enter the breadth of the rectangle: ");
double breadth = input.nextDouble();

double rectangleOfArea = length * breadth;

return rectangleOfArea;

}
}