package auction;

import static auction.CodeGenerator.makeCode;

public class CodeStrategy {
    public static String generate(Product product) {
        double price = product.getPrice();
        if (price >= 1000) {
            return makeCode("Gold-" + product.getId());
        } else if (price >= 500) {
            return makeCode("Silver-" + product.getId());
        } else {
            return makeCode("Bronze-" + product.getId());
        }
    }
}
