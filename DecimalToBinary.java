import java.util.Scanner;

class DecimalToBinary {
public static void main(String[] args) {
Scanner user_input = new Scanner(System.in);
        
System.out.print("Enter decimal number: ");
int number = user_input.nextInt();
        
int[] binary = new int[100];
int i = 0;
        

while (number != 0) {
binary[i] = number % 2;  
number = number / 2;     
i++;
        }
        

System.out.print("Binary value is: ");
for (int j = i - 1; j >= 0; j--) {
System.out.print(binary[j]); 
        }
        
       
    }
}
