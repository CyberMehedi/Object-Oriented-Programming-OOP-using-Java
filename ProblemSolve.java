class ProblemSolve{

public double Solving(){
double mehedi = 1000;
double interest = mehedi*0.10;
double addTotal = mehedi+interest;
return addTotal;

}
public static void main(String[]args){

ProblemSolve Object1 = new ProblemSolve();
double RcvAmnt = Object1.Solving();
double  FinalAmount = RcvAmnt - (RcvAmnt*0.20);

System.out.println("Mehedi`s final amount is "+FinalAmount);

}
}