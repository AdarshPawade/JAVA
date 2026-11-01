import java.util.*;
import java.util.Scanner;
public class Pipe{
    public static void main(String... args){
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        int n = sc.nextInt();
        int m = sc.nextInt();

         int i = sc.nextInt();
        int j = sc.nextInt();

        int incSum = 0;
        int outSum = 0;
        int[] arr=new int[n];
        int[] arr2=new int[m];
        for(i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
            arr[i]-=r;
            incSum += arr[i];
        }
        for(j=0;j<arr2.length;j++){
            arr2[j]=sc.nextInt();
            arr2[j]-=r;
             outSum += arr2[j];
        }
        if(incSum==outSum){
            System.out.println("Balance");
        }
        else if(incSum > outSum){
            int inDiff = (incSum - outSum) + r ;
            inDiff*=-1;
            System.out.print(inDiff);  
        }
        else if(outSum > incSum){
            int outDiff =  (outSum -incSum) + r  ; 
            System.out.print(outDiff);

        }
        sc.close();

    }
}
