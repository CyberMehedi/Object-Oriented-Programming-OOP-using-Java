import java.util.Scanner;
public class problemSovlingJan6{

public static void main(String[] args){
 
Scanner input=new Scanner(System.in);
System.out.print("Enter customer name: ");

String CusName=input.nextLine();

System.out.print("Enter the EPF basic Salary: ");
double Basicsalary = input.nextDouble();
System.out.println("Customer Name is "+CusName);

double HousingAllowance=Basicsalary*0.10;
System.out.println("The Housing Allowance is = "+HousingAllowance);

double epf=Basicsalary*0.03;
System.out.println("The EPF is= "+epf);

double NetPay=Basicsalary+HousingAllowance-epf;
System.out.println("Net Pay Salary is = "+NetPay);
}
}