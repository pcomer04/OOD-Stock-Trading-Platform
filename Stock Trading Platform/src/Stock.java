public class Stock {
    private String ticker;
    private String name;
    private double currentPrice;

    public Stock(String ticker, String name, double currentPrice){
        this.ticker = ticker;
        this.name = name;
        this.currentPrice = currentPrice;
    }

    public String getTicker(){
        return ticker;
    }

    public String getName(){
        return name;
    }

    public double getCurrentPrice(){
        return currentPrice;
    }
}
