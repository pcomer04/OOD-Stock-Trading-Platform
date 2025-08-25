import java.util.ArrayList;
import java.util.List;

public class User {
    public String name;
    private List<Portfolio> portfolios;

    public User(String name){
        this.name = name;
        this.portfolios = new ArrayList<>();
    }

    public double getNetWorth(){
        return portfolios.stream().mapToDouble(Portfolio::getValue).sum();
    }
}
