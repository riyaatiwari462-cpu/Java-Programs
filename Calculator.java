import java.util.Scanner;
public class Calculator{
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Enter first number: ");
		double num1 = input.nextDouble();
	
		System.out.print("Enter an operator(+, -, *, /): ");
		char operator = input.next().charAt(0);

		System.out.print("Enter second number: ");
		double num2 = input.nextDouble();

		double result;
		
		switch(operator) {
			case '+':
				result = num1 + num2;
				System.out.println("Answer= " + result);
				break;

			case '-':
				result = num1 - num2;
				System.out.println("Answer = " + result);
				break;

			case '*':
				result = num1 * num2;
				System.out.println("Answer = " + result);
				break;

			case '/':
				if(num2!=0) {
					result = num1 / num2;
					System.out.println("Answer = " + result);
				} 
				else {
					System.out.println("Error: Cannot divide by 0");
				}
				break;
			default:
				System.out.println("Invalid Operator.");
		}
		input.close();
	}
}



