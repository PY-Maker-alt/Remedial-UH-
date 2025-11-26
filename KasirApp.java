import java.util.ArrayList;

class Product {
    protected String name;
    protected double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public double getTotalPrice() {
        return price;
    }

    public String getType() {
        return "Product";
    }
}

class Food extends Product {

    public Food(String name, double price) {
        super(name, price);
    }

    @Override
    public double getTotalPrice() {
        return price - (price * 0.10); // diskon 10%
    }

    @Override
    public String getType() {
        return "Food";
    }
}

class Drink extends Product {

    public Drink(String name, double price) {
        super(name, price);
    }

    @Override
    public double getTotalPrice() {
        return price + (price * 0.05); // pajak 5%
    }

    @Override
    public String getType() {
        return "Drink";
    }
}

class Snack extends Product {

    public Snack(String name, double price) {
        super(name, price);
    }

    @Override
    public double getTotalPrice() {
        double disc = price - (price * 0.05); // diskon 5%
        return disc + (disc * 0.02); // pajak 2%
    }

    @Override
    public String getType() {
        return "Snack";
    }
}

public class KasirApp {
    public static void main(String[] args) {

        ArrayList<Product> list = new ArrayList<>();

        // data barang
        list.add(new Food("Nasi Goreng", 20000));
        list.add(new Drink("Es Jeruk", 10000));
        list.add(new Snack("Keripik", 7000));
        list.add(new Drink("Kopi Susu", 15000));
        list.add(new Food("Bakso", 18000));

        double total = 0;

        System.out.println("=== DAFTAR BELANJA ===");

        for (Product p : list) {
            double finalPrice = p.getTotalPrice();
            total += finalPrice;

            System.out.println("------------------------");
            System.out.println("Nama        : " + p.name);
            System.out.println("Jenis       : " + p.getType());
            System.out.println("Harga Asli  : " + p.price);
            System.out.println("Harga Akhir : " + finalPrice);
        }

        System.out.println("------------------------");
        System.out.println("TOTAL BELANJA : " + total);
    }
}
