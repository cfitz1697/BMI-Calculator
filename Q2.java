import java.util.Scanner;
public class Q2 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter your weight (lbs): ");
		double weight = input.nextDouble();
		System.out.println("Enter your height (in): ");
		double height = input.nextDouble();
		
		double bmi = ((weight * 703) / (height * height));
		
		if (bmi < 18.5) {
			System.out.printf("Your BMI is %.1f, and you are Underweight", bmi);
		}
		else if (18.5 <= bmi && bmi < 24.9) {
			System.out.printf("Your BMI is %.1f, and you are Normal weight", bmi);
		}
		else if (25 <= bmi && bmi < 29.9) {
			System.out.printf("Your BMI is %.1f, and you are Overweight", bmi);
		}
		else if (bmi >= 30) {
			System.out.printf("Your BMI is %.1f, and you are Obese", bmi);
		}
		else {
			System.out.print("Go see a doctor!");
		}
	}
}
