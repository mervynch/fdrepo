package Testassign;

public class ElectronicProduct extends Product implements Taxable {

    public ElectronicProduct(int id, String name, double price) {
        super(id, name, price);
    }

    public double calculateDiscount() {
        return price * 0.05;
    }

    public double calculateTax() {
        return price * 0.18;
    }

    public double calculateFinalPrice() {
        return price - calculateDiscount() + calculateTax();
    }
   
}