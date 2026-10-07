
public class Sum2DArray {
    public static void main(String[] args) {
        
        int[][] matrix = {
            {3, 5, 1},
            {2, 8, 4},
            {7, 0, 6}
        };

        int sum = 0;

       
        for (int i = 0; i < matrix.length; i++) {     
            for (int j = 0; j < matrix[i].length; j++) {
                sum += matrix[i][j];                     
            }
        }

        
        System.out.println("The sum of all elements in the 2D array is: " + sum);
    }
}
