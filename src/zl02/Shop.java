package zl02;

public class Shop {
    public static void main(String[] args) {
        Product[] products = {new Electronics("Telefon", 1500, "Elektronika", 24),
                new FoodProduct("Chleb", 4.50, "Pieczywo", "20.12.2026"),
                new Electronics("Komputer", 3000, "Elektronika", 12),
                new FoodProduct("Masło", 7.99, "Nabiał", "20.12.2027"),
                new Product("Samochód", 30000, "Motoryzacja")
        };

        for (Product product : products) {
            System.out.println(product.getDescription());
        }
    }
}
