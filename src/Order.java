import java.util.ArrayList;
import java.util.List;

public class Order {
    private int id;
    private List<Product> products = new ArrayList<>();
    public Order(){

    }

    public Order(int id, List<Product> products) {
        this.id = id;
        this.products = products;
    }
public double total(){
        double total = 0.0;
        for (Product product : products){
            total += product.getPrice();

        }return total;
}
public void showCart(){
    System.out.println("******************************");
    for (Product product : products) {
        System.out.println("Name: " + product.getName());
        System.out.println("Price: " + product.getPrice());
        System.out.println("-----------------------------");

    }
    System.out.println("******************************");
}
public void addProductToCart(Product product){
        products.add(product);

}
    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ",products=" + products +
                '}';

    }
}
