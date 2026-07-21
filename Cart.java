import java.util.Map;
import java.util.HashMap;


public class Cart {

    public HashMap<Product, Integer> Items;

    public Cart(){
        this.Items = new HashMap<>();
    }

public void addProduct (Product product, int quantity){

        if (quantity < product.stock) {
            int qttInCart = this.Items.getOrDefault (product, 0);
            this.Items.put(product, qttInCart + quantity);
            product.stock -= quantity;

            System.out.println("\n-----CURRENT METHOD OF STOCK-----");
            System.out.println("SUCESS! " + quantity + " of " + product.name + " added on cart!");
            System.out.println("Current stock: " + product.stock);

        }else if (quantity == product.stock){
            int qttInCart = this.Items.getOrDefault (product, 0);
            this.Items.put(product, qttInCart + quantity);
            
            product.stock -= quantity;

            System.out.println("\nCurrent stock: 0 quantities of " +product.name);

        }else{
            System.out.println("\nERROR: Cannot add " + quantity + "x " + product.name + ". Insufficient stock (Available: " + product.stock + ")");
            System.out.println("Please enter a valid quantity");
        }
    }
}