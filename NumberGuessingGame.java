import java.util.Random;
import java.util.Scanner;
public class NumberGuessingGame{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Random random=new Random();
        int secretNumber=random.nextInt(100)+1;//random.nextInt(100) generates a random number from 0 to 99 and +1 changes the range to 1 to 100.        
        int guess;
        int attempts=0;
        System.out.println("====Number Guessing Game====");
        System.out.println("Guess a Number between 1 to 100");
        do{
        guess=sc.nextInt();
        attempts++;
        if(guess > secretNumber){
            System.out.println("Too High!");
            System.out.println("Secret Number is: "+ secretNumber);

        }else if(guess < secretNumber){
           System.out.println("Too Low!");
           System.out.println("Secret Number is: "+ secretNumber);
        }else{
            System.out.println("Congratulations! You guessed the number.");
            System.out.println("Total attempts: "+ attempts);
        }
    }while(guess !=secretNumber);
    sc.close();
    }
    }