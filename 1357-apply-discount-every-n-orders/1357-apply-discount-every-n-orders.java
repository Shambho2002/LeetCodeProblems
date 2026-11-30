class Cashier {
    private int n;
    private int discount;
    private int customerCount;

    private HashMap<Integer, Integer> productPrices;

    public Cashier(int n, int discount, int[] products, int[] prices) {

        this.n = n;
        this.discount = discount;
        this.customerCount = 0;

        productPrices = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            productPrices.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {

        double bill = 0.0;

        // Calculate the subtotal
        for (int i = 0; i < product.length; i++) {

            int price = productPrices.get(product[i]);

            bill += (double) price * amount[i];
        }

        // Count the current customer
        customerCount++;

        // Apply discount to every nth customer
        if (customerCount % n == 0) {

            bill = bill * (100 - discount) / 100.0;
        }

        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */