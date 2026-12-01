public class wordchain{
    public static String last_word = "eagles";
    private String name;
    private int score;

    public wordchain(String title){
        name = title;
        score = 0;
    }
    public int getScore(){
        return score;
    }
    public void updateScore(String word){
        if (word.substring(0,2).equals(last_word.substring(last_word.length()-2,last_word.length()))){
            last_word = word;
            score += 3;
        }
        else if (word.substring(0,1).equals(last_word.substring(last_word.length()-1,last_word.length()))){
            last_word = word;
            score += 1;
        }
    }
}