import java.util.Scanner;
public class GetNumberSum{

public static void main(String[] args){
 
Scanner input=new Scanner(System.in);

System.out.print("Enter Number: ");

int num = input.nextInt();

System.out.println(num);

int[] ArDrn = new int[num];
int sum1=0;
int sum2=0; 

for (int i=0; i<num;i++){
ArDrn[i] =input.nextInt();
//sum1 =sum1 + ArDrn[i];

}
System.out.println("The number you enetered below ");
for (int j=0; j<num;j++){
sum2 =sum2 + ArDrn[j];
System.out.println("The value are you entered : "+ArDrn[j]);
}
double average = ;
//System.out.println("The sum of numbers you have enetered number : "+sum1);
System.out.println("The sum of numbers you have enetered number: "+sum2);
System.out.println("The sum of numbers you have enetered number: "+average);
}
} 