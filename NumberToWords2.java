import java.util.Scanner;

public class NumberToWords2 {
public static void main(String[] args) {
Scanner input = new Scanner(System.in);

System.out.print("Enter a number: ");
int num =input.nextInt();

int [] num2= new int[num];
int rem=0; 
int qua=num;
do{
qua = qua%10;
rem = num%10;
num2[i]=rem;
int i=i+1;



}while qua !=0;






}
}