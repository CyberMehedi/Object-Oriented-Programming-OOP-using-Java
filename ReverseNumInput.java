import java.util.Scanner;

class ReverseNumInput {
public static void main(String[] args) {

Scanner input= new Scanner(System.in);
System.out.print("Enter a number: ");
int num1=input.nextInt();

int [] num= new int[num1];

System.out.print("Enter numbers:");

for (int i = 0; i < num1; i++) {
num[i] = input.nextInt();
        }

System.out.println("Numbers in reverse order:");
for (int i = num.length - 1; i >= 0; i--) {
System.out.println(num[i]);
        }}
}