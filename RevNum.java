
public static void main(String[] args) {
        string num=12345 ;
        int rev = 0;
        System.out.println("original number : " +num);
        while(num !=0){
            int digit = num %10;
            rev = rev*10+digit;
            num = num/10;
            
        }
        
        System.out.println("reversed number : " +rev);
            
        
        
        
    }
}
