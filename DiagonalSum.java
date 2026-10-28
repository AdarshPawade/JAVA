import java.util.Scanner;

public class DiagonalSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter rows and columns (Square matrix expected): ");
        int row = sc.nextInt();
        int col = sc.nextInt();
        
        if (row != col) {
            System.out.println("Error: Diagonals only exist in a square matrix.");
            return;
        }
        
        
        int[][] arr = new int[row][col]; 
        
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        
        int leftSum = 0;
        int rightSum = 0;
        
        
        for (int i = 0; i < row; i++) {
            leftSum += arr[i][i];                  
            rightSum += arr[i][row - i - 1];       
        }
        
        System.out.println("Left Diagonal Sum: " + leftSum);
        System.out.println("Right Diagonal Sum: " + rightSum);
    }
}
