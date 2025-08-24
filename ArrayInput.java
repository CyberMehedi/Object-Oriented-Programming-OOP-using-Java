import java.util.Scanner;
class ArrayInput{
public static void main(String [] args){

Scanner TakeInput = new Scanner(System.in);
System.out.println("Please enter the number of any number: ");
int Rcv= TakeInput.nextInt();

int[] a=new int[Rcv];
//System.out.println(a);
for (int i=0;i<Rcv;i++){
a[i]=TakeInput.nextInt();
System.out.println("aaaaaaaa");

}
for (int i=0;i<Rcv;i++){
a[i]=TakeInput.nextInt();
System.out.println("a[j]");

}
}