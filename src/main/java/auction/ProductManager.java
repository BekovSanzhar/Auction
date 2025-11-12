package auction;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Scanner;

public class ProductManager {
    private Product[] products;
    private int count;
    private ObjectMapper mapper = new ObjectMapper();
    private File file;

    public ProductManager() {
        try {
            URL resource = getClass().getClassLoader().getResource("products.json");
            if (resource != null) file = new File(resource.toURI());
            else file = new File("src/main/resources/products.json");
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }

        loadProducts();
    }

    private void loadProducts() {
        if (!file.exists() || file.length() == 0) {
            products = new Product[100];
            count = 0;
            System.out.println("Файл пуст. Начнем добавление товаров.");
            return;
        }

        try {
            Product[] arr = mapper.readValue(file, Product[].class);
            products = new Product[100];
            count = arr.length;
            for (int i = 0; i < count; i++) products[i] = arr[i];
        } catch (IOException e) {
            e.printStackTrace();
            products = new Product[100];
            count = 0;
        }
    }

    public Product[] getGoods() {
        Product[] res = new Product[count];
        for (int i = 0; i < count; i++) res[i] = products[i];
        return res;
    }

    public void addProductInteractive() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Хотите добавить товар? (да/нет): ");
            String ans = scanner.nextLine().trim().toLowerCase();
            if (ans.equals("нет")) break;
            if (ans.equals("да")) {
                System.out.print("Введите ID: ");
                String id = scanner.nextLine().trim();
                System.out.print("Введите название: ");
                String name = scanner.nextLine().trim();
                System.out.print("Введите цену: ");
                double price = scanner.nextDouble();
                scanner.nextLine();
                Product p = new Product(id, name, price);
                products[count++] = p;
                saveProducts();
                displayProducts();
            } else System.out.println("Введите 'да' или 'нет'");
        }
    }

    public void saveProducts() {
        Product[] arrToSave = new Product[count];
        for (int i = 0; i < count; i++) arrToSave[i] = products[i];
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(file, arrToSave);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void displayProducts() {
        System.out.println("\nТекущий список товаров:");
        for (int i = 0; i < count; i++) System.out.println(products[i]);
    }
}