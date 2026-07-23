import java.util.ArrayList;

public class Main{
    public static void main (String [] args){

       ArrayList<Product> shop = new ArrayList<>();

       shop.add(new Product("Smart phone (Iphone 18 pro max) 1TB", "Electronics", 1800.0, 30));
       shop.add(new Product("Apple Watch Series 11", "Electronics", 499.0, 55));
       shop.add(new Product("Smart TV LG OLED evo AI G6 65", "Electronics", 2299.0, 27));
       shop.add(new Product("MacBook Pro 14 (Apple Silicon M5)", "Electronics", 2000.0, 28));
       shop.add(new Product("Sony WH-1000XM5 Headphones", "Electronics", 348.0, 46));
       shop.add(new Product("Logitech MX Master 3S Mouse", "Electronics", 99.0, 56));
       shop.add(new Product("Keychron Q1 Max Mechanical Keyboard", "Electronics", 210.0, 43));
       shop.add(new Product("Samsung Smart Front Load Washing Machine", "Appliances", 899.0, 35));
       shop.add(new Product("Bosch 800 Series Smart Dishwasher", "Appliances", 1099.0, 33));
       shop.add(new Product("Breville Barista Express Coffee Machine", "Appliances", 749.0, 29));
       shop.add(new Product("Panasonic Inverter Microwave Oven", "Appliances", 250.0, 41));
       shop.add(new Product("Dyson V15 Detect Vacuum Cleaner", "Appliances", 749.0, 31));
       shop.add(new Product("Herman Miller Aeron Office Chair", "Furniture", 1600.0, 23));

       Joker services = new Joker();

       ArrayList<Product> out = services.productFilter(shop);

       for (int i = 0; i < out.size(); i++){
          Product actualProduct = out.get(i);

          double discountPrice = services.applyDiscount(actualProduct.price);

          System.out.println("\nThe premium electronic product is: " +actualProduct.name);
          System.out.println("|Original price: $" +actualProduct.price);
          System.out.println("|with 10% OFF: $" +discountPrice);
       }

       double totalStock = services.calculateTotal(out);

       System.out.println("\n--------------------------------------------------");
       System.out.println("\nTotal value of premium stock " +totalStock);

       services.showPricesProducts(out);

       Cart myCart = new Cart();

       myCart.addProduct(out.get(0), 1);
       myCart.addProduct(out.get(1), 4);
       myCart.addProduct(out.get(2), 3);

       System.out.println("\nCOUPON WANT10");
       services.calculateCartTotal(myCart, "WANT10");


       Product iphone = new Product ("Smart phone (Iphone 18 pro max) 1TB", "Electronics", 1800, 30);
       Product tvLG = new Product ("Smart TV LG OLED evo AI G6 65", "Electronics", 2299, 27);

       myCart = new Cart();

       myCart.addProduct(iphone, 2);
       myCart.addProduct(tvLG, 3);

       myCart.removeProduct(tvLG, 3);

       Joker.calculateCartTotal (myCart,"WANT10");

       Joker.checkout(myCart, "WANT10");
       Joker.checkout(myCart, "WANT10");
    }
}