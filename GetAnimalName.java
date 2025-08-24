import java.util.Scanner;
public class GetAnimalName{

public static void main(String[] args){
 
Scanner input=new Scanner(System.in);

System.out.print("Enter a Number: ");

int num = input.nextInt();

System.out.println(num);

String[] aiu = new String[num];

for (int i=0;i<num;i++){
aiu[i] = input.nextLine();

//System.out.println(aiu[i]);
 
}
for (int j=0;j<num;j++){
System.out.println(aiu[j]);
}
}
}

