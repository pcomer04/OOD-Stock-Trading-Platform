import java.util.ArrayList;
import java.util.List;

public class Portfolio {
    private List<Holding> holdings = new ArrayList<>();;
    private List<Trade> trades = new ArrayList<>();;

    public void addTrade(Trade trade){
        trades.add(trade);
        if (trade instanceof BuyTrade){
            Holding newHolding = new Holding(
                trade.getStock(),
                trade.getQuantity(),
                Math.round((trade.getPrice() / trade.getQuantity()) * 100.0) / 100.0
            );
            holdings.add(newHolding);
        } else if (trade instanceof SellTrade){
            for (Holding holding : holdings) {
                if (holding.getStock().equals(trade.getStock())) {
                    int newQuantity = holding.getQuantity() - trade.getQuantity();
                    if (newQuantity > 0) {
                        holding.setQuantity(newQuantity);
                    } else {
                        holdings.remove(holding);
                    }
                    break;
                }
            }
        }

    }

    public double getValue(){
        return holdings.stream().mapToDouble(Holding::getValue).sum();
    }
}
