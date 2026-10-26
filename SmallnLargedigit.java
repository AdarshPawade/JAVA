
// Variables declared OUTSIDE the loop so they persist and stay in scope
int small = 9; 
int large = 0;

while (num > 0) {
    int digit = num % 10;
    
    if (digit < small) { 
        small = digit; 
    }
    if (digit > large) { 
        large = digit; 
    }
    
    num = num / 10;
}

// Now these are fully accessible and correct!
System.out.println("Smallest digit: " + small);
System.out.println("Largest digit: " + large);
