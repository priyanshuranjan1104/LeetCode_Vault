class Cashier {
    public final int n;
    public final int discount;
    public int count = 0;
    public final int[] priceMap = new int[201];

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for (int i = 0; i < products.length; i++) {
            priceMap[products[i]] = prices[i];
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        count++;
        double total = 0.0;
        for (int i = 0; i < product.length; i++) {
            total += priceMap[product[i]] * amount[i];
        }
        if (count % n == 0) {
            total *= (100.0 - discount) / 100.0;
        }
        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */