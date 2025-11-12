package auction;

public class Product {
    private String id;
    private String name;
    private double price;
    private double initialPrice;
    private String honoraryCode;
    private State state;

    public Product() {
    }

    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.initialPrice = price;
        this.state = State.IN_STOCK;
    }

    public void startSale() {
        if (state == State.IN_STOCK) state = State.FOR_SALE;
    }

    public void raisePrice(double amount) {
        if (state == State.FOR_SALE) price += amount;
    }

    public void withdraw() {
        if (state == State.FOR_SALE && price == initialPrice) state = State.IN_STOCK;
    }

    public void giveToTheWinner() {
        if (state == State.IN_STOCK) {
            System.out.println("Нельзя выдать товар прямо со склада");
        } else if (state == State.FOR_SALE) {
            if (price <= 0) {
                System.out.println("Нельзя выдать товар бесплатно");
            } else {
                state = State.SOLD;
                honoraryCode = CodeGenerator.generate(this);
                System.out.printf("Товар %s уже был продан, почетный код: %s\n", name, honoraryCode);
            }
        } else {
            System.out.println("Товар уже продан");
        }
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getInitialPrice() {
        return initialPrice;
    }

    public String getHonoraryCode() {
        return honoraryCode;
    }

    public State getState() {
        return state;
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Название: %s | Цена: %.2f | Состояние: %s | Код: %s",
                id, name, price, state, honoraryCode);
    }
}