import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.Random;
import java.util.Scanner;

@Component
public class Game {

    private Scanner input;
    private Random random;

    @Autowired
    public Game() {
        this.input = new Scanner(System.in);
        this.random = new Random();
    }

    public void play() {

        System.out.println("Let's play Rock, Paper, Scissors!");
        System.out.println("Say \"Rock\", \"Paper\", or \"Scissors\" to indicate your choice. Otherwise say \"Quit\" to quit.");

        String choice = input.nextLine();
        choice = choice.toLowerCase();

        int tienum = 0;
        int winnum = 0;
        int lossnum = 0;

        while (!choice.equals("quit")) {

            int choicenum = 0;

            if (choice.equals("rock")) {
                choicenum = 1;
            } else if (choice.equals("paper")) {
                choicenum = 2;
            } else if (choice.equals("scissors")) {
                choicenum = 3;
            } else {
                while (choicenum == 0) {
                    System.out.println("Sorry, it looks like you didn't enter a correct input. Try again.");
                    choice = input.nextLine();
                    choice = choice.toLowerCase();
                    if (choice.equals("rock")) {
                        choicenum = 1;
                    } else if (choice.equals("paper")) {
                        choicenum = 2;
                    } else if (choice.equals("scissors")) {
                        choicenum = 3;
                    } else if (choice.equals("quit")) {
                        System.exit(0);
                    }
                }
            }

            int compnum = random.nextInt(3) + 1;

            if (compnum == 1) {
                System.out.println("Computer chose rock");
            }
            if (compnum == 2) {
                System.out.println("Computer chose paper");
            }
            if (compnum == 3) {
                System.out.println("Computer chose scissors");
            }

            if (choicenum == compnum) {
                System.out.println("It's a tie");
                tienum++;
            } else if (choicenum == 1 && compnum == 3) {
                System.out.println("you win!");
                winnum++;
            } else if (choicenum == 3 && compnum == 2) {
                System.out.println("you win!");
                winnum++;
            } else if (choicenum == 2 && compnum == 1) {
                System.out.println("you win!");
                winnum++;
            } else {
                System.out.println("you lose.");
                lossnum++;
            }

            System.out.println("wins:" + winnum);
            System.out.println("loses:" + lossnum);
            System.out.println("ties:" + tienum);

            System.out.println("Let's play again! \n \n");

            System.out.println("Say \"Rock\", \"Paper\", or \"Scissors\" to indicate your choice. Otherwise say \"Quit\" to quit.");
            choice = input.nextLine();
            choice = choice.toLowerCase();
        }

        if (choice.equals("quit")) {
            return;
        }
    }
}
