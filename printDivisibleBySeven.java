public static void printDivisibleBySeven(int a, int b) {
    if (a > b) { // Handle swapped inputs
        int temp = a; a = b; b = temp;
    }

    // Find the first multiple of 7 starting from 'a'
    int start = a;
    if (start % 7 != 0) {
        start = start + (7 - (start % 7)); 
    }

    // Loop steps by 7 instead of 1
    for (int i = start; i <= b; i += 7) {
        System.out.println(i);
    }
}

