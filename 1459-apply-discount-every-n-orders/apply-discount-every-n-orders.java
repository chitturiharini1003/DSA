class Cashier {
    private final int[] priceById = new int[201];
    private final int n;
    private final double discountMultiplier;
    private int customerCount = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discountMultiplier = (100.0 - discount) / 100.0;
        for (int i = 0; i < products.length; i++) {
            priceById[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;
        long subtotal = 0;
        for (int i = 0; i < product.length; i++) {
            subtotal += (long) priceById[product[i]] * amount[i];
        }
        if (customerCount % n == 0) {
            return subtotal * discountMultiplier;
        }
        return subtotal;
    }
}