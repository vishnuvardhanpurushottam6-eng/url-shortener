public class Base62 {

    private static final String ALPHABET =
            "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

    public static String encode(long n) {

        if (n < 0) {
            throw new IllegalArgumentException("Number must not be negative");
        }

        StringBuilder code = new StringBuilder();

        do {
            code.append(ALPHABET.charAt((int)(n % 62)));
            n = n / 62;
        } while (n > 0);

        return code.reverse().toString();
    }

    public static void main(String[] args) {
        String result = encode(125);
        System.out.println("Base62 Code: " + result);
    }
}