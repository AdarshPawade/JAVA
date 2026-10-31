import java.util.Scanner;
import java.util.*;
  
public class TravelingCost {
    public static void main(String[] args) {
        
    
     int r1=20;
     int r2=40;
     int x=300;
     int hours=0;
     int cal1=0;
     
     Scanner sc = new Scanner(System.in);
     int n = sc.nextInt();
     

     if(x%60==0){
        hours=x/60;
        if( hours<=n){
            cal1=r1*hours;
            System.out.println(cal1);

        }
        else{
            int price=r1*n;

            int LeftHours=hours-n;
            LeftHours*=r2;
            System.out.println(price+LeftHours);
        }
    }
        if(x%60!=0){ 
            hours=x/60;
            hours+=1;
        if( hours<=n){
            cal1=r1*n;

        }
        else{
            int price=r1*n;

            int LeftHours=hours-n;
            LeftHours*=r2;
            System.out.println(price+LeftHours);
        
            

        }
    
}
     }
     }

