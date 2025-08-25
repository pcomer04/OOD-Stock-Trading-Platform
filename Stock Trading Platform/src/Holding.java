public class Holding {
    private Stock stock;
    private int quantity;
    private double avgCost;

    public Holding(Stock stock, int quantity, double avgCost){
        this.stock = stock;
        this.quantity = quantity;
        this.avgCost = avgCost;
    }

    public Stock getStock(){
        return stock;
    }

    public int getQuantity(){
        return quantity;
    }

    public double getAvgCost(){
        return avgCost;
    }

    public void setQuantity(int newQuantity){
        quantity = newQuantity;
    }

    public double getValue(){
        return quantity * stock.getCurrentPrice();
    }
}
