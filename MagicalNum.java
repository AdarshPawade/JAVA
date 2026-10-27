import java.util.Scanner;
import java.util.*;

public class MagicalNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if(num%2==0){
            System.out.println(num * 2);

        }
        else{
            num+=1;
            System.out.println(num*2);

        }
    }

    
}
