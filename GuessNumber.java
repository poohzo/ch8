import java.util.Random;
import java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        Random rand= new Random();
        int guess =rand.nextInt(100);
        int number;
        boolean isCorrect = false;
        int score=100;

        while (!isCorrect) {
            IO.print("Please Enter guess Number");
            number= scanner.nextInt();

            if(number>guess){
                IO.print("To Much");
                score--;
            }
            if(number<guess){
                IO.print("Less Number");
                score--;
            }
            if(number==guess){
                isCorrect=true;
            } 
        }
        IO.print("Congreaturation");
        IO.print("You Score"+score);
    }catch (InputMismatchException e){
    IO.println("InCorrect");
    }
}
