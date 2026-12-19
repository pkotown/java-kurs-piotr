package zl02;

public class Product {
    private String name;
    private double price;
    private String category;

    public Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getDescription() {
        return "Nazwa: " + name + ", cena: " + price + " zł";
    }
}
