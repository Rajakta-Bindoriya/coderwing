import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Inventory
{    
    private static List<Product> inventory = new ArrayList<>();

    public static  void addProduct(Product product)
    {
        inventory.add(product);
    }
    
    public static void viewInventory()
    {
        
        System.out.println("Viewing all products in Inventory...");
        if(inventory.isEmpty())
        {
            System.out.println("No products in inventory.");
        }
        else
        {
            for(Product product : inventory)
            {
                System.out.println("Product Name: " + product.getName() + ", Quantity: " + product.getQuantity() + ", Price: Rs" + product.getPrice());
            }
        }
        

    }
    
    private static Product findProductByName(String name) {
        for (Product p : inventory) {
            if (p.getName() != null && p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }
    
    public static void main(String[] args)
    {
        System.out.println("Welcome to the Inventory Management System!");
        Scanner sc = new Scanner(System.in);

        while(true)
        {
            System.out.println("Please select an option:");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product");
            System.out.println("3. Remove Product");
            System.out.println("4. View All Products");
            System.out.println("5. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice)
            {
                case 1:
                    System.out.print("Enter product name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter quantity: ");
                    int quantity = 0;
                    try {
                        quantity = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number for quantity. Using 0.");
                    }

                    System.out.print("Enter price: ");
                    double price = 0.0;
                    try {
                        price = Double.parseDouble(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number for price. Using 0.0.");
                    }

                    Product newProduct = new Product(name, quantity, price);
                    addProduct(newProduct);
                    System.out.println("Product added: " + name);
                    break;
                case 2:
                    System.out.print("Enter product name to update: ");
                    String updateName = sc.nextLine();
                    Product toUpdate = findProductByName(updateName);
                    if (toUpdate == null) {
                        System.out.println("Product not found: " + updateName);
                    } else {
                        System.out.print("Enter new quantity: ");
                        int newQty = 0;
                        try { newQty = Integer.parseInt(sc.nextLine()); } catch (NumberFormatException e) { System.out.println("Invalid quantity. Keeping previous value."); newQty = toUpdate.getQuantity(); }
                        System.out.print("Enter new price: ");
                        double newPrice = 0.0;
                        try { newPrice = Double.parseDouble(sc.nextLine()); } catch (NumberFormatException e) { System.out.println("Invalid price. Keeping previous value."); newPrice = toUpdate.getPrice(); }
                        toUpdate.setQuantity(newQty);
                        toUpdate.setPrice(newPrice);
                        System.out.println("Product updated: " + toUpdate.getName());
                    }
                    break;
                case 3:
                    System.out.print("Enter product name to remove: ");
                    String removeName = sc.nextLine();
                    Product toRemove = findProductByName(removeName);
                    if (toRemove == null) {
                        System.out.println("Product not found: " + removeName);
                    } else {
                        inventory.remove(toRemove);
                        System.out.println("Product removed: " + removeName);
                    }
                    break;        
                case 4:
                    viewInventory();
                    break;
                case 5:
                    System.out.println("Exiting the system. Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        
    }
}