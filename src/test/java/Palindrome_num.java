
public class Palindrome_num {

	public static void main(String[] args) {

		int num = 222;
		int originalNumber = num;
		int reverseNumber = 0;
		int remainder = 0;
	
		while(num!=0) {
			
			remainder = num%10;
			reverseNumber = reverseNumber * 10 + remainder;
			num = num/10;
		}
		
		if(reverseNumber==originalNumber) {
			System.out.println("It's a palindrome number");
		}
		else {
			System.out.println("It's not a palindrome number");
		}
	}
	
//num = 0, reverseNumber=222, remainder=2

}
