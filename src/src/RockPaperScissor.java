package src;

import java.util.Random;
import java.util.Scanner;

public class RockPaperScissor {

	public static void main(String[] args) {
		System.out.println("Welcome to Rock Paper Scissor Game");
		Scanner sc = new Scanner(System.in);
		choice();

		Random random = new Random();
		int number = random.nextInt(3) + 1;

		System.out.println("Enter your choice:");
		int input = sc.nextInt();
		
		
		if(input<1 || input>3) {
			System.out.println("Invalid choice. Please enter 1, 2, or 3.");
		}
		else {
			String[] names= {"Rock","Paper","Scissor"};
			String userChoice = names[input - 1];
            String systemChoice = names[number - 1];
            
            if (input == number) {
                System.out.println("Match Draw!\nYou chose " + userChoice + "\nSystem chose " + systemChoice);
            } else if ((input == 1 && number == 3) || 
                       (input == 2 && number == 1) || 
                       (input == 3 && number == 2)) {
                System.out.println("You won the game!\nYou chose " + userChoice + "\nSystem chose " + systemChoice);
            } else {
                System.out.println("You lost the game.\nYou chose " + userChoice + "\nSystem chose " + systemChoice);
            }
		}

	}

	public static void choice() {
		System.out.println("Select One out of three:");
		System.out.println("1 -> Rock\n2 -> Paper\n3 -> Scissor");
	}

}
