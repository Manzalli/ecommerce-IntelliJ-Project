import java.util.ArrayList;

public class Joker {
public ArrayList<Product> productFilter (ArrayList<Product> list){
    ArrayList<Product> service = new ArrayList<>();

    for (int i =0; i < list.size(); i++){
        Product actualProduct = list.get(i);

        if (actualProduct.category.equals("Electronics") && actualProduct.price >= 500){
            service.add(actualProduct);
            }
        }
    return service;
    }

    public double calculateTotal (ArrayList<Product> listt){
    double sumEquals = 0;

    for (int i = 0; i < listt.size(); i++){
        sumEquals += listt.get(i).price;
        }

        return sumEquals;
    }

    public double applyDiscount (double originalPrice){

    return originalPrice * 0.90;
    }

    public void showPricesProducts (ArrayList<Product> deluxeProduct) {

        Product productExpensive = deluxeProduct.get(0);

        for (int i = 1; i < deluxeProduct.size(); i++){
            Product currentExpensiveProduct = deluxeProduct.get(i);

                if (currentExpensiveProduct.price > productExpensive.price ) {
               productExpensive = currentExpensiveProduct;
            }
        }
        System.out.println("The most expensive product is: " +productExpensive.name+ "\n|Costing $" +productExpensive.price);
        System.out.println("\n----------------");

        Product cheapestProduct = deluxeProduct.get(0);

        for (int i = 1; i < deluxeProduct.size(); i++){
            Product currentCheapestProduct = deluxeProduct.get(i);

            if (currentCheapestProduct.price < cheapestProduct.price) {
                cheapestProduct = currentCheapestProduct;
            }
        }
        System.out.println("\nAnd the most cheapest product is: " +cheapestProduct.name+ "\n|Costing $" +cheapestProduct.price);
    }

    public void calculateCartTotal (Cart cart, String coupon){
            double total = 0;
        for(int i = 0; i < cart.Items.size(); i++){
        total += cart.Items.get(i).price;
        }

        if (coupon.equals ("WANT10")){
            total *= 0.90;
            System.out.println("Successfully! The coupon WANT10 has applied! You has 10% OFF");

        }else if (!coupon.equals("")){
            System.out.println("WARNING! Invalid coupon!");
            }

        System.out.println("The cart price is: " +total);

        }
    }