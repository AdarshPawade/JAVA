public class Arr2d {

   
    public static int calculateSum(int[][] matrix) {
        int sum = 0;
        
      
        for (int i = 0; i < matrix.length; i++) {
           
            for (int j = 0; j < matrix[i].length; j++) {
               
                sum += matrix[i][j]; 
            }
        }
        return sum;
    }

    public static void main(String[] args) {
     
        int[][] numbers = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

       
        int specificElement = numbers[1][2]; 
        System.out.println("Accessed element at row 1, column 2: " + specificElement); // 

        int totalSum = calculateSum(numbers);
        System.out.println("The sum of all elements in the 2D array is: " + totalSum); // 
    }
}

