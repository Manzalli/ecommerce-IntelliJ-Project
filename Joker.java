import java.util.ArrayList;

public class Joker {
    public ArrayList<Product> productFilter(ArrayList<Product> list) {
        ArrayList<Product> service = new ArrayList<>();

        for (int i = 0; i < list.size(); i++) {
            Product actualProduct = list.get(i);

            if (actualProduct.category.equals("Electronics") && actualProduct.price >= 500) {
                service.add(actualProduct);
            }
        }
        return service;
    }

    public double calculateTotal(ArrayList<Product> listt) {
        double sumEquals = 0;

        for (int i = 0; i < listt.size(); i++) {
            sumEquals += listt.get(i).price;
        }

        return sumEquals;
    }

    public double applyDiscount(double originalPrice) {

        return originalPrice * 0.90;
    }

    public void showPricesProducts(ArrayList<Product> deluxeProduct) {

        Product productExpensive = deluxeProduct.get(0);

        for (int i = 1; i < deluxeProduct.size(); i++) {
            Product currentExpensiveProduct = deluxeProduct.get(i);

            if (currentExpensiveProduct.price > productExpensive.price) {
                productExpensive = currentExpensiveProduct;
            }
        }
        System.out.println("The most expensive product is: " + productExpensive.name + "\n|Costing $" + productExpensive.price);
        System.out.println("\n----------------");

        Product cheapestProduct = deluxeProduct.get(0);

        for (int i = 1; i < deluxeProduct.size(); i++) {
            Product currentCheapestProduct = deluxeProduct.get(i);

            if (currentCheapestProduct.price < cheapestProduct.price) {
                cheapestProduct = currentCheapestProduct;
            }
        }
        System.out.println("\nAnd the most cheapest product is: " + cheapestProduct.name + "\n|Costing $" + cheapestProduct.price);
    }

    public static void calculateCartTotal(Cart cart, String coupon) {
        double total = 0;
        for (Product product : cart.Items.keySet()) {

            int quantity = cart.Items.get(product);

            total += product.price * quantity;

        }

        System.out.println("The price without applying coupon is: " + total);

        if (coupon.equals("WANT10")) {
            total *= 0.90;
            System.out.println("\nThe coupon WANT10 was applied! You have 10% OFF");

        } else if (!coupon.equals("")) {
            System.out.println("\nWARNING! Invalid coupon!");
        }

        System.out.println("\nThe cart price is: " + total);
    }

    public static void checkout(Cart cart, String coupon) {
        if (cart.Items.isEmpty()) {
            System.out.println("\nERROR! Empty cart!");
            return;
        }

        System.out.println("\n==========================================");
        System.out.println("               RECEIPT                    ");
        System.out.println("==========================================");

        calculateCartTotal(cart, coupon);

        cart.Items.clear();

        System.out.println("\n==========================================");
        System.out.println("SUCCESS: Purchase completed! Cart is now empty.");
        System.out.println("==========================================");
    }
}