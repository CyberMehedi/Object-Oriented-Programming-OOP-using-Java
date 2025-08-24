import java.util.Scanner;

class PractialTypeC4 {
public static void main(String[] args) {
Scanner input = new Scanner(System.in);

String EmpName;
double BasicSalary, Allowance, Allowance2, Tax, Netpay, BasSalryMT;
  
System.out.print("Enter Employee name : ");
EmpName= input.nextLine();
System.out.print("Enter Employee Basic Salary : ");
BasicSalary= input.nextDouble();

Allowance = BasicSalary*0.10;
Allowance2 = BasicSalary+Allowance;
Tax = BasicSalary*0.05;
BasSalryMT = BasicSalary-Tax; 
Netpay = BasicSalary + Allowance - Tax;

System.out.println("Enter Employee Name: "+EmpName);
System.out.println("Emp NetPay : "+Netpay);





}
}
