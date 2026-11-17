public class cruise{
    private int amount;
    private double price;
    public cruise(int capacity, double cost){
        amount = capacity;
        price = cost;
    }

    public void setPrice(double new_cost){
        price = new_cost;
    }
    public void checkResponse(String phrase){
        if (phrase.indexOf("cruise") > -1){
            amount++;
        }
    }
    public double calculateRevenue(){
        double discounted = price;
        if (amount <= 300 && amount >= 200){
            discounted = price - 350;
        }
        else if (amount > 300){
            discounted = price - 500;
        }
        return (discounted * amount);

    }
}