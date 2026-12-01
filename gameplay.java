import java.util.Scanner;
public class gameplay{
    private int turns;

    public gameplay(){
        turns = 0;
    }
    public void updateTurn(){
        turns += 1;
    }

    public void main(){
        Scanner sc = new Scanner(System.in);
        wordchain john = new wordchain("john");
        wordchain james = new wordchain("james");
        gameplay game = new gameplay();
        for(int x = 0; x < 10; x++){
            System.out.println("Player 1, what is your word");
            String new_word = sc.nextLine();
            john.updateScore(new_word);

            System.out.println("Player 2, what is your word");
            String new_word_2 = sc.nextLine();
            james.updateScore(new_word_2);
            updateTurn();
        }
        if (john.getScore() > james.getScore()){
            System.out.println("Player 1 wins");
        }
        else if (john.getScore() == james.getScore()){
            System.out.println("Tie!");
        }
        else{
            System.out.println("Player 2 wins");
        }
        System.out.println(john.getScore() + " - " + james.getScore());
    }
}