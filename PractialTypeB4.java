import java.util.Scanner;

class PractialTypeB4 {
public static void main(String[] args) {
Scanner input = new Scanner(System.in);

String[] names = new String[4];
int[] ages = new int[4];
double[] salaries = new double[4];

for (int i = 0; i < 4; i++) {

System.out.print("Enter Person`s Name: ");
names[i] = input.nextLine();
System.out.print("Enter Person`s Age: ");
ages[i] = input.nextInt();
input.nextLine(); 
System.out.print("Enter Person`s Salary: ");
salaries[i] = input.nextDouble();
input.nextLine(); 

 
}
System.out.println("Four person names, ages and salaries are below: ");
for (int i = 0; i < 4; i++) {

System.out.println("Name: " + names[i]);
System.out.println("Age: " + ages[i]);
System.out.println("Salary: " + salaries[i]);
 }

}
}
