package Testassign;

abstract class Product implements Taxable {

    protected int productId;
    protected String productName;
    protected double price;

    public Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

  
    public abstract double calculateDiscount();
    public abstract double calculateFinalPrice();

   
    public void displayDetails() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Initial Price: " + price);
    }

public class Main {
    public static void main(String[] args) {

        Taxable p1 = new ElectronicProduct(123, "Samasung S24", 70000);
        Taxable p2 = new StationaryProduct(456, "Books", 100);

        processProduct(p1);
        processProduct(p2);
    }

    static void processProduct(Taxable product) {
        product.displayDetails();
        System.out.println("Discount: " + product.calculateDiscount());
        System.out.println("Tax: " + ((Taxable) product).calculateTax());
        System.out.println("Final Price: " + product.calculateFinalPrice());
        
    }
}

}
