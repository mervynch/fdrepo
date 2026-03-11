package Testassign;

public class StationaryProduct extends Product implements Taxable {

    public StationaryProduct(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
	public
    double calculateDiscount() {
        return price * 0.05;
    }public 

    @Override
   double calculateTax() {
        return price * 0.12;
    }

    @Override
	public
    double calculateFinalPrice() {
        double discount = calculateDiscount();
        double tax = calculateTax();
        return price - discount + tax;
    }
}