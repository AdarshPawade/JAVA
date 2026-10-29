public static void Fibonacci(int terms) {
    if (terms <= 0) return;
    
    int first = 0, second = 1;
    System.out.print("Fibonacci Series: ");

    for (int i = 1; i <= terms; i++) {
        System.out.print(first + " ");
        
       
        int next = first + second;
        first = second;
        second = next;
    }
    System.out.println();
}
