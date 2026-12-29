package Day29;
import java.util.Random;
import java.util.Scanner;
class game{
    public int number;
    public int inputNumber;
    public int noOfGuesses;

    public int getNoOfGuesses() {
        return noOfGuesses;
    }

    public void setNoOfGuesses(int noOfGuesses) {
        this.noOfGuesses = noOfGuesses;
    }
    game(){
        Random rand = new Random();
        this.number = rand.nextInt(100);
    }
    public void takeUserInput(){
        System.out.println("Guesses the number");
        Scanner sc = new Scanner(System.in);
        this.inputNumber = sc.nextInt();
    }
    public boolean isCorrectNumber(){
        noOfGuesses++;
        if(inputNumber==number){
            System.out.format("Yes you guessed it right,It was %d you guessed in %d attempts\n",number,noOfGuesses);
            return true;

        }
        else if(inputNumber>number){
            System.out.println("Too high...");
        }else if(inputNumber<number){
            System.out.println("Too low...");
        }
        return false;
    }
}
public class Game_GuessTheNumber {
    static void main() {
        game g = new game();
        boolean b = false;
        while(!b){
            g.takeUserInput();
            b = g.isCorrectNumber();
        }
    }
}
