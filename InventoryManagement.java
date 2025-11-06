/*Design an inventory management system using a singly linked list where each node stores information about an 
item such as Item Name, Item ID, Quantity, and Price. Implement the following functionalities:
1. Add an item at the beginning, end, or at a specific position.
2. Remove an item based on Item ID.
3. Update the quantity of an item by Item ID.
4. Search for an item based on Item ID or
Item Name.
5. Calculate and display the total value of inventory (Sum of Price * Quantity for each item).
6. Sort the inventory based on Item Name or Price in ascending or descending order.
Hint:
* Use a singly linked list where each node represents an item in the inventory.
Implement sorting using an appropriate algorithm (e.g., merge sort) on the linked list.
* For total value calculation, traverse through the list and sum up Quantity * Price for each item.
 */
import java.util.*;

class Item {
    String name;
    int id;
    int quantity;
    double price;
    Item next;

    Item(String name, int id, int quantity, double price) {
        this.name = name;
        this.id = id;
        this.quantity = quantity;
        this.price = price;
        this.next = null;
    }
}

class Inventory {
    Item head = null;
    Scanner sc = new Scanner(System.in);

   
    void addAtBeginning(String name, int id, int quantity, double price) {
        Item newItem = new Item(name, id, quantity, price);
        newItem.next = head;
        head = newItem;
    }

    
    void addAtEnd(String name, int id, int quantity, double price) {
        Item newItem = new Item(name, id, quantity, price);
        if (head == null) {
            head = newItem;
            return;
        }
        Item temp = head;
        while (temp.next != null)
            temp = temp.next;
        temp.next = newItem;
    }

   
    void addAtPosition(int pos, String name, int id, int quantity, double price) {
        if (pos == 1) {
            addAtBeginning(name, id, quantity, price);
            return;
        }
        Item newItem = new Item(name, id, quantity, price);
        Item temp = head;
        for (int i = 1; i < pos - 1 && temp != null; i++)
            temp = temp.next;
        if (temp == null)
            System.out.println("Position out of range.");
        else {
            newItem.next = temp.next;
            temp.next = newItem;
        }
    }


    void removeById(int id) {
        if (head == null) {
            System.out.println("Inventory is empty.");
            return;
        }
        if (head.id == id) {
            head = head.next;
            System.out.println("Item removed successfully.");
            return;
        }
        Item temp = head, prev = null;
        while (temp != null && temp.id != id) {
            prev = temp;
            temp = temp.next;
        }
        if (temp == null)
            System.out.println("Item not found.");
        else {
            prev.next = temp.next;
            System.out.println("Item removed successfully.");
        }
    }

   
    void updateQuantityById(int id, int newQty) {
        Item temp = head;
        while (temp != null) {
            if (temp.id == id) {
                temp.quantity = newQty;
                System.out.println("Quantity updated successfully.");
                return;
            }
            temp = temp.next;
        }
        System.out.println("Item not found.");
    }

    void searchById(int id) {
        Item temp = head;
        while (temp != null) {
            if (temp.id == id) {
                System.out.println("Item Found → ID: " + temp.id + ", Name: " + temp.name + ", Qty: " + temp.quantity + ", Price: " + temp.price);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Item not found.");
    }

    
    void searchByName(String name) {
        Item temp = head;
        boolean found = false;
        while (temp != null) {
            if (temp.name.equalsIgnoreCase(name)) {
                System.out.println("Item Found → ID: " + temp.id + ", Name: " + temp.name + ", Qty: " + temp.quantity + ", Price: " + temp.price);
                found = true;
            }
            temp = temp.next;
        }
        if (!found)
            System.out.println("Item not found.");
    }

    
    void displayAll() {
        if (head == null) {
            System.out.println("No items in inventory.");
            return;
        }
        Item temp = head;
        System.out.println("---- Inventory Items ----");
        while (temp != null) {
            System.out.println("ID: " + temp.id + ", Name: " + temp.name + ", Qty: " + temp.quantity + ", Price: " + temp.price);
            temp = temp.next;
        }
    }

    
    void totalValue() {
        double total = 0;
        Item temp = head;
        while (temp != null) {
            total += temp.price * temp.quantity;
            temp = temp.next;
        }
        System.out.println("Total Inventory Value = " + total);
    }
}

public class InventoryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Inventory inv = new Inventory();

        while (true) {
            System.out.println("\n1.Add at Beginning  2.Add at End  3.Add at Position  4.Remove by ID");
            System.out.println("5.Update Quantity  6.Search by ID  7.Search by Name  8.Display All  9.Total Value  10.Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> {
                    System.out.print("Enter Name, ID, Quantity, Price: ");
                    inv.addAtBeginning(sc.next(), sc.nextInt(), sc.nextInt(), sc.nextDouble());
                }
                case 2 -> {
                    System.out.print("Enter Name, ID, Quantity, Price: ");
                    inv.addAtEnd(sc.next(), sc.nextInt(), sc.nextInt(), sc.nextDouble());
                }
                case 3 -> {
                    System.out.print("Enter Position, Name, ID, Quantity, Price: ");
                    inv.addAtPosition(sc.nextInt(), sc.next(), sc.nextInt(), sc.nextInt(), sc.nextDouble());
                }
                case 4 -> {
                    System.out.print("Enter Item ID to remove: ");
                    inv.removeById(sc.nextInt());
                }
                case 5 -> {
                    System.out.print("Enter Item ID and new Quantity: ");
                    inv.updateQuantityById(sc.nextInt(), sc.nextInt());
                }
                case 6 -> {
                    System.out.print("Enter Item ID: ");
                    inv.searchById(sc.nextInt());
                }
                case 7 -> {
                    System.out.print("Enter Item Name: ");
                    inv.searchByName(sc.next());
                }
                case 8 -> inv.displayAll();
                case 9 -> inv.totalValue();
                case 10 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
