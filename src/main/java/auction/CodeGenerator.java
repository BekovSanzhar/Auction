package auction;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class CodeGenerator {

    public static String generate(Product product) {
        double price = product.getPrice();
        String base;

        if (price >= 1000) {
            base = "Gold -" + product.getId();
        } else if (price >= 500) {
            base = "Silver - " + product.getId();
        } else {
            base = "Bronze- " + product.getId();
        }
        return makeCode(base);
    }


    public static String makeCode(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            return convertToString(md.digest(input.getBytes()));
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        return "";
    }

    private static String convertToString(byte[] array) {
        return IntStream.range(0, array.length / 4).map(i -> array[i]).map(i -> (i < 0) ? i + 127 : i)
                .mapToObj(Integer::toHexString).collect(Collectors.joining());
    }
}
