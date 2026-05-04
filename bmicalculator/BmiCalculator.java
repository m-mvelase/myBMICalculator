
import java.util.Scanner;
import java.util.Locale;

public class BmiCalculator{
	
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("What is your name?: ");
		String name = sc.nextLine();
		System.out.println("What is your surname?: ");
		String surname = sc.nextLine();
		System.out.println("What is your gender?: ");
		String gender = sc.nextLine();
		System.out.println("How old are you?: ");
		int age = sc.nextInt();
		System.out.println("Do you have a medical aid? if yes specify: ");
		String ma = sc.nextLine();
		System.out.print("");
		String none = sc.nextLine();
		System.out.println("Input your date of birth, wring only the year: ");
		int id = sc.nextInt();
		System.out.println("Your mobile number: ");
		System.out.print("+27 ");
		int num = sc.nextInt();
		System.out.println("What is your nearest health care?: ");
		String hc = sc.nextLine();
		System.out.print("");
		String nun = sc.nextLine();
		System.out.println("The current city you live in: ");
		String city = sc.nextLine();
		System.out.print("");
		String non = sc.nextLine();
		sc.useLocale(Locale.US);
		
		
		
		char repeat= 0;
		
		
		do{
			int unitChoice = getunitChoice(sc);
			
			double weight = (unitChoice == 1) ? getValidInput(sc, "Enter~your~weight~in~kilograms : ", 10, 600)
					: getValidInput(sc, "Enter~your~weight~in~pounds : ", 22, 1300);
			double height = (unitChoice == 1) ? getValidInput(sc, "Enter~your~height~in~meters : ", 0.5, 2.5)
					: getValidInput(sc, "Enter~your~weight~in~inches", 20, 100);
					
			double bmi = calculateBMI(unitChoice, weight, height);
			System.out.println("Your BMI is " + bmi);
		determineBMICategory(unitChoice, bmi);
			//repeat = askTorepeat(sc);
			System.out.println();
		}while(repeat == 'Y' || repeat == 'y');
		
		System.out.println(surname+"!"+ " Having this kind of BMI at "+ age + " years old can be managable, by simply going to " );
		System.out.println(nun + "," + " for a personalized diet and checkups, we can be able to contact your medical aid "+ none );
		System.out.println(" for the discouted offers, and if you don't have a medical aid, no need to worry, there are more health service providers we can refer you to at " );
		System.out.println(city + "," + " you will recieve a call in no time regarding the booking on your nearest healthcare service provider at " + city );
		System.out.println("A HEALTHY BODY IS A HAPPY MIND!");
	}
	//unit - Matric and imperial
	public static int getunitChoice(Scanner sc){
		int choice;
		
		while(true){
		System.out.println("Select~a~preferred~unit:\n"
				+"1.Metric~(kg, m)\n"
				+"2.Imperial~(lbs, in)\n"
				+"PLease~select~either~option~1~or~option~2");
			if(sc.hasNextInt()){
				choice = sc.nextInt();
				if(choice == 1 || choice == 2){
					break;
				}else {
					System.out.println("INVALID CHOICE!! Please enter either 1 or 2");
				}
			}else {
				System.out.println("INVALID INPUT!! Please enter a number (1 or 2)");
				sc.next();
			}
		}
		return choice;
	}
	
	public static double getValidInput(Scanner sc, String prompt, double min, double max){
		double value;
		
		while(true){
			System.out.println(prompt);
			
			if(sc.hasNextDouble()){
				value = sc.nextDouble();
				if(value >= min && value <= max){
					break;
				}else{
					System.out.printf("Please enter a value between %.f and %.f.\n", min, max);
				}
			}else{
				System.out.println("INVALID INPUT. Please enter a value");
				sc.next();
				}
				
			}
			return value;
		}
		
		
	
	
	public static double calculateBMI(int unitChoice, double weight, double height){
		double totalBMI;
		
		if(unitChoice == 1){
			totalBMI = weight / (height*height);
		}else{
			totalBMI = (703*weight)/(height*height);
		}
		
		return totalBMI;
	}
	
	public static void determineBMICategory(int unitChoice, double bmi){
		if(bmi < 18.6 && bmi > 0){
			System.out.println("Underweight");
		}else if(bmi >= 18.6 && bmi < 25){
			System.out.println("Average");
		}else if(bmi >= 30 && bmi <35){
			System.out.println("Obese");
		}else{
			System.out.println("Severely OBESE!!!");
		}
		
		
	}

	
}