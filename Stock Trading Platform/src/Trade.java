
import java.sql.Date;

public abstract class Trade {
    private Date date;
    private int quantity;
    private double price;
    private Stock stock;

    public Date getDate(){
        return date;
    }

    public int getQuantity(){
        return quantity;
    }

    public double getPrice(){
        return price;
    }

    public Stock getStock(){
        return stock;
    }
}
