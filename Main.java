import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double total = 0;
        double discount;

        System.out.print("Enter number of products: ");
        int n = input.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter product price: ");
            double price = input.nextDouble();
            total = total + price;
        }

        if (total >= 50) {
            discount = total * 0.10;
        } else {
            discount = 0;
        }

        System.out.println("Total price: " + total);
        System.out.println("Discount: " + discount);
        System.out.println("Final price: " + (total - discount));
    }
}
