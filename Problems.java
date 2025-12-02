package methods_Problems;

public class Problems {

// write a method that return square of a number

	int square(int n) {
		return n * n;
	}

// Write a method that return cube of a number	

	int mycube(int n) {
		return n * n * n;
	}

// write a method that return sum of two number	

	int mysum(int a, int b) {
		return a + b;
	}

//write a method that return the greatest of three number 

	int mynumber(int a, int b, int c) {
		if (a > b) {
			if (a > c) {
				return a;
			} else {
				return c;
			}
		} else {
			if (b > c) {
				return b;
			} else {
				return c;
			}
		}
	}

//Write a method that retrun true if the number is even else false 

	boolean mynumber (int a) {
		if (a % 2 == 0)
		return true;
	else 
		return false;
			
	}
	
// write a method that return a factorial of a number 
	
	int myfact (int num) {
		int fact = 1;
		for (int i = 1; i <= 1; i++) {
			fact = fact*i;
		}
		return fact;
		
	}

//Write a metho that return a reverse of a number
	
	int myreverse ( int a) {
		int reversed = 0;
		while (a != 0) {
			int digit = a % 10 ;
			reversed = reversed * 10 + digit ;
			a /= 10;
		}
		return reversed;
	}
	
//write a method that return a number is prime or not 
	
	boolean isPrime (int n) {
		if ( n < 2) return false;
		for (int i = 2; i * i <= n; i++)
			if (n % i == 0) return false;
		return true;
	}

//write a method that return the count of number 
	
	int mycount ( int a) {
		int count = 0;
		while ( a != 0) {
		   a /= 10;
		   count++;
		}
		return count ;
	}
	
	

}
