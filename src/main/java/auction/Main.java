package auction;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProductManager manager = new ProductManager();
        manager.displayProducts();
        manager.addProductInteractive();

        Scanner scanner = new Scanner(System.in);
        Product[] products = manager.getGoods();

        while (true) {
            System.out.println("\nВыберите товар по номеру (0 для выхода):");
            for (int i = 0; i < products.length; i++)
                System.out.printf("%d: %s\n", i + 1, products[i].getName());

            int choice = scanner.nextInt();
            scanner.nextLine();
            if (choice == 0) break;
            if (choice < 1 || choice > products.length) continue;

            Product p = products[choice - 1];
            System.out.println("\nВыбран товар: " + p);

            System.out.println("Доступные действия:");
            System.out.println("1. Выставить на аукцион");
            System.out.println("2. Поднять цену");
            System.out.println("3. Выдать победителю");
            System.out.println("4. Снять с торгов");
            System.out.println("5. Отобразить информацию о товаре");

            int action = scanner.nextInt();
            scanner.nextLine();

            switch (action) {
                case 1 -> p.startSale();
                case 2 -> {
                    System.out.print("Введите сумму для повышения: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();
                    p.raisePrice(amount);
                }
                case 3 -> p.giveToTheWinner();
                case 4 -> p.withdraw();
                case 5 -> System.out.println(p);
            }

            manager.saveProducts();
            System.out.println("\nТекущее состояние товара:");
            System.out.println(p);
        }

        System.out.println("Выход из программы.");
    }
}