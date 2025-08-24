import java.util.Scanner;

public class Array2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[] number = new double[5];
        double sum = 0;

        System.out.print("Please enter 5 numbers: ");

        // Input loop
        for (int i = 0; i < number.length; i++) {
            number[i] = input.nextDouble();
        }

        // Sum calculation loop
        for (int i = 0; i < number.length; i++) {
            sum += number[i];
        }

        // Output sum and average
        System.out.println("The sum is: " + sum);

        double avg = sum / number.length;
        System.out.println("Average is: " + avg);
	
	double max = number[0]; 
	double min = number[0]; 
	for (int i = 1; i < number.length; i++) {
    	if (max < number[i]) {
        max = number[i];
    	}
	if (min > number[i]) {
        min = number[i];
    	}

	}

	System.out.println("Maximum = " + max);
	System.out.println("Minimum = " + min);

    }
}
