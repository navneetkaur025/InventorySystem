import java.util.ArrayList;

class Inventory {
    ArrayList<Product> products = new ArrayList<>();

    void addProduct(Product p) {
        products.add(p);
        System.out.println("Product Added");
    }

    void viewProducts() {
        for (Product p : products) {
            System.out.println(p.id + " " + p.name + " " + p.price);
        }
    }

    void deleteProduct(int id) {
        products.removeIf(p -> p.id == id);
        System.out.println("Product Deleted");
    }

    void updateProduct(int id, double newPrice) {
        for (Product p : products) {
            if (p.id == id) {
                p.price = newPrice;
                System.out.println("Product Updated");
            }
        }
    }
}
