import java.util.*;

class ProductItem {
    int id;
    float price;

    ProductItem(int id, float price) {
        this.id = id;
        this.price = price;
    }

    public String toString() {
        return "ID: " + id + " PRICE: " + price;
    }

    float getPrice() {
        return price;
    }
}

class Shop {
    int custid;
    Vector<ProductItem> itemsv;

    Shop(int custid) {
        this.custid = custid;
        itemsv = new Vector<>();
    }

    public void addItem(ProductItem pit) {
        itemsv.addElement(pit);
        System.out.println("Added -> " + pit);

        // Display all items after adding
        System.out.println("\n--- CURRENT ITEMS ---");
        float total = 0.0f;
        for (ProductItem item : itemsv) {
            System.out.println(item);
            total += item.getPrice();
        }
        System.out.println("Total Amount so far: " + total);
    }

    public void removeItem(int id) {
        for (int i = 0; i < itemsv.size(); i++) {
            if (itemsv.get(i).id == id) {
                System.out.println("Removed -> " + itemsv.get(i));
                itemsv.remove(i);
                return;
            }
        }
        System.out.println("Item with ID " + id + " not found!");
    }

    public void pay() {
        float amt = 0.0f;
        for (ProductItem item : itemsv) {
            amt += item.getPrice();
        }
        System.out.println("Total Amount: " + amt);
    }
}

public class ShopDemo1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Shop shop = new Shop(1);

        int choice, id = 0;

        do {
            System.out.println("\n--- SHOP MENU ---");
            System.out.println("1. Add Item");
            System.out.println("2. Remove Item");
            System.out.println("3. View Bill (Pay)");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter price of product: ");
                    float price = sc.nextFloat();
                    ProductItem item = new ProductItem(id++, price);
                    shop.addItem(item);
                    break;

                case 2:
                    System.out.print("Enter item ID to remove: ");
                    int rid = sc.nextInt();
                    shop.removeItem(rid);
                    break;

                case 3:
                    shop.pay();
                    break;

                case 4:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 4);

        sc.close();
    }
}
