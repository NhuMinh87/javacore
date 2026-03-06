package exam;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Product p = new Product();

        System.out.print("Enter product id: ");
        p.setId(sc.nextInt());
        sc.nextLine();

        System.out.print("Enter product name: ");
        p.setName(sc.nextLine());

        System.out.print("Enter thumbnail path: ");
        p.setThumbnail(sc.nextLine());

        System.out.print("Enter price: ");
        p.setPrice(sc.nextDouble());

        System.out.print("Enter quantity: ");
        p.setQty(sc.nextInt());
        sc.nextLine();

        System.out.print("Enter description: ");
        p.setDescription(sc.nextLine());

        System.out.println("\nProduct Information:");
        p.displayInfo();

        System.out.print("\nEnter order quantity: ");
        int orderQty = sc.nextInt();

        if (p.checkAvailability(orderQty)) {

            double totalPrice = p.placeOrder(orderQty);

            System.out.println("Order successful!");
            System.out.println("Total price: " + totalPrice);

        } else {

            System.out.println("Not enough quantity in stock.");

        }

        sc.close();
    }
}