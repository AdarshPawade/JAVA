
import java.util.Scanner;
 class Main {
     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

          System.out.print("Enetr string to reverse:  ");
          String original = sc.nextLine();
         System.out.println("Original String: " + original);
         for(int i=original.length()-1;i>=0;i--){
             System.out.print(original.charAt(i));
         }

      System.out.println();
         sc.close();
    

       
         }


     }
    
