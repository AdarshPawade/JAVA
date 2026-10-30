import java.util.Scanner;

public class StrongNum {

    
    public static int fact(int num) {
        
        if (num == 0 || num == 1) {
            return 1;
        }
        
        return num * fact(num - 1);
    }

   
    public static void verifyStrongNumber(int num) {
        int originalNum = num; 
        int sum = 0;

        while (num != 0) {
            int digit = num % 10;
            
            
            sum += recursiveFactorial(digit); 
            
            num /= 10;
        }

        
        if (sum == originalNum) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int num = sc.nextInt();
        
        verifyStrongNumber(num);
        sc.close();
    }
}
