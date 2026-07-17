import java.util.ArrayList;

public class Cart {

    public ArrayList<Product> Items;

    public Cart(){
        this.Items = new ArrayList<>();
    }

public void addProduct (Product product, int quantity){

        if (quantity < product.stock) {
            this.Items.add(product);
            product.stock -= quantity;

            System.out.println("\n-----CURRENT METHOD OF STOCK-----");
            System.out.println("SUCESS! " + quantity + " of " + product.name + " added on cart!");
            System.out.println("Current stock: " + product.stock);

        }else if (quantity == product.stock){
            this.Items.add(product);
            product.stock -= quantity;

            System.out.println("\nCurrent stock: 0 quantities of " +product.name);

        }else{
            System.out.println("\nERROR: Cannot add " + quantity + "x " + product.name + ". Insufficient stock (Available: " + product.stock + ")");
            System.out.println("Please enter a valid quantity");
        }
    }
}