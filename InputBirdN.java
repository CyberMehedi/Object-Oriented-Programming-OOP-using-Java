import java.util.Scanner;
public class InputBirdN{

public static void main(String[] args){
 
Scanner input=new Scanner(System.in);

System.out.print("Enter a Number: ");

int num = input.nextInt();

System.out.println(num);

String[] Assignment = new String[num];

for (int i=0;i<num;i++){
Assignment[i] = input.nextLine();

//System.out.println(aiu[i]);
 
}
for (int j=0;j<num;j++){
System.out.println(Assignment[j]);
}
}
}

