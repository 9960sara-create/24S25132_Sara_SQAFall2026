import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double total = 0;
        double discount = 0;

        System.out.print("Enter number of products: ");

        if (!input.hasNextInt()) {
            System.out.println("Invalid input");
            return;
        }

        int n = input.nextInt();

        if (n < 0) {
            System.out.println("Invalid number of products");
            return;
        }

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter product price: ");

            if (!input.hasNextDouble()) {
                System.out.println("Invalid input");
                return;
            }

            double price = input.nextDouble();

            if (price < 0) {
                System.out.println("Invalid price");
                return;
            }

            total = total + price;
        }

        if (total >= 50) {
            discount = total * 0.10;
        }

        System.out.println("Total price: " + total);
        System.out.println("Discount: " + discount);
        System.out.println("Final price: " + (total - discount));
    }
}
