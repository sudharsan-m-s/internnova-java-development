import java.util.Scanner;

public class task6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] matrix = new int[3][3];

        int sum = 0;

        System.out.println("Enter 3 x 3 Matrix Elements:");

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print("Element [" + i + "][" + j + "]: ");

                matrix[i][j] = sc.nextInt();

                sum += matrix[i][j];
            }
        }

        System.out.println("\n----- Matrix -----");

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print(matrix[i][j] + "\t");
            }

            System.out.println();
        }

        System.out.println("\nSum of Matrix Elements: " + sum);

        sc.close();
    }
}