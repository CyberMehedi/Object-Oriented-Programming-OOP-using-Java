import java.util.Scanner;

public class MultiTable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num;
        System.out.print("Enter any number: ");
        num = input.nextInt();

        for (int i = 1; i <= 10; i++) {
		int numTo= num * i;
            System.out.println(num + " X " + i + " = " + numTo);
        }
    }
}
