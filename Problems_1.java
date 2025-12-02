package methods_Problems;

public class Problems_1 {
	
	public static void main(String[] args) {
		
		Problems pro = new Problems();
		
		int square = pro.square(4);
		System.out.println("The Square of Number 4 is = " + square);
		pro.mycube(5);
		System.out.println("The Cube of number 5 is = " + pro.mycube(5));
		pro.mysum(5,8);
		System.out.println("The sum of two Number is = " + pro.mysum(5, 8));
		pro.mynumber(10, 11, 12);
		System.out.println("The Gretest number is = " + pro.mynumber(10, 11, 12));
		pro.mynumber(6);
		System.out.println(" Print true if the Number is Even else false  = " + pro.mynumber(6));
		pro.myfact(7);
		System.out.println("The factorial of number 7 is = " + pro.myfact(7));
		pro.myreverse(1234);
		System.out.println("The reverser number is =" + pro.myreverse(1234));
		pro.isPrime(5);
		System.out.println("If the number is prime it will print true else false = " + pro.isPrime(5));
		pro.mycount(4321);
		System.out.println("the count of this number is = " + pro.mycount(4321));
		
		
	}
	

}
