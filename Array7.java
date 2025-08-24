import java.util.Scanner;

public class Array7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[][] A = new int[2][3];
        int[][] B = new int[2][3];

        // Input values into array A
        for (int row = 0; row < 2; row++) {
            for (int col = 0; col < 3; col++) {
                A[row][col] = input.nextInt();
            }
        }

           System.out.println("Array A:");
        for (int row = 0; row < 2; row++) {
            for (int col = 0; col < 3; col++) {
                System.out.print(A[row][col] + " ");
            }
            System.out.println();
        }
	for (int row = 0; row < 2; row++) {
            for (int col = 0; col < 3; col++) {
                B[row][col] = input.nextInt();
            }
        }

           System.out.println("Array B:");
        for (int row = 0; row < 2; row++) {
            for (int col = 0; col < 3; col++) {
                System.out.print(B[row][col] + " ");
            }
            System.out.println();
        }

    }
}
