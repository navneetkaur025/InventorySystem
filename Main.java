import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Inventory inv = new Inventory();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1 Add 2 View 3 Update 4 Delete 5 Exit");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter id name price: ");
                int id = sc.nextInt();
                String name = sc.next();
                double price = sc.nextDouble();
                inv.addProduct(new Product(id, name, price));
            }
            else if (choice == 2) {
                inv.viewProducts();
            }
            else if (choice == 3) {
                System.out.print("Enter id and new price: ");
                int id = sc.nextInt();
                double price = sc.nextDouble();
                inv.updateProduct(id, price);
            }
            else if (choice == 4) {
                System.out.print("Enter id: ");
                int id = sc.nextInt();
                inv.deleteProduct(id);
            }
            else {
                break;
            }
        }
    }
}