public class candyjar{
    private int amount;
    private String type;
    public candjar(int total, String kind){
        amount = total;
        type = kind;
    }
    public String takeCandy(int taken){
        if (taken > amount){
            amount = 0;
            return "" + amount + " pieces have been taken. there is now 0 candy in the bowl";
        }
        else{
            amount -= taken;
            return "you have removed " + taken + " pieces. there is now " + amount + " left.";
            }
    }
}