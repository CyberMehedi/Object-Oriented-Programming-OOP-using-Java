import java.util.*;
class InputEmNameS{
public static void main(String [] args){

Scanner input = new Scanner(System.in);
double Salary, Recv;
String Name;
System.out.print("Enter Emply Name : ");
Name = input.nextLine();
System.out.print("Enter Emply Salary : ");
Salary = input.nextInt();
InputEmNameS Obj = new InputEmNameS();

Obj.Allowance(Salary);

double TotalAmt = Obj.Allowance(Salary);
System.out.println(TotalAmt);
}
public double Allowance(double RcvSalary){
double Total;
double HA = RcvSalary*0.08;
double LA = RcvSalary*0.10;
Total = HA+LA;
return Total;
}
}
