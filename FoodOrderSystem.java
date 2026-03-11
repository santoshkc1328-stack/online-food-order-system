import java.util.*;

class FoodOrderSystem {

    public static void main(String[] args) {

        Queue<String> orders = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Online Food Order Processing System ---");
            System.out.println("1. Place Order");
            System.out.println("2. Process Order");
            System.out.println("3. Display Pending Orders");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:
                    System.out.print("Enter food order: ");
                    String order = sc.nextLine();
                    orders.add(order);
                    System.out.println("Order placed successfully!");
                    break;

                case 2:
                    if(orders.isEmpty()) {
                        System.out.println("No orders to process.");
                    } else {
                        System.out.println("Processing order: " + orders.poll());
                    }
                    break;

                case 3:
                    if(orders.isEmpty()) {
                        System.out.println("No pending orders.");
                    } else {
                        System.out.println("Pending Orders: " + orders);
                    }
                    break;

                case 4:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while(choice != 4);

        sc.close();
    }
}