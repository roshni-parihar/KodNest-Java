package OOPs;

public class Mobile {
    String brand;
    String model;
    double price;

    void call() {
        System.out.println("Calling from " + brand + " " + model + "...");
    }

    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
        Mobile m1 = new Mobile();
        m1.brand = "Samsung";
        m1.model = "Galaxy S24";
        m1.price = 74999.0;

        m1.displayDetails();
        m1.call();
    }
}
