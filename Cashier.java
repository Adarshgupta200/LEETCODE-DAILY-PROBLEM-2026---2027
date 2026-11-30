import java.util.*;  
class Cashier {
    int n,discount,count;
    Map<Integer,Integer> priceMap;

    public Cashier(int n,int discount,int[] products,int[] prices) {
        this.n=n;
        this.discount=discount;
        this.count=0;
        this.priceMap=new HashMap<>();
        for(int i=0;i<products.length;i++) {
            priceMap.put(products[i],prices[i]);
        }
    }

    public double getBill(int[] product,int[] amount) {
        count++;
        double total=0;
        for(int i=0;i<product.length;i++) {
            total+=priceMap.get(product[i])*amount[i];
        }
        if(count%n==0) {
            total=total*(100-discount)/100.0;
        }
        return total;
    }
    public static void main(String[] args) {
        Cashier cashier = new Cashier(3, 20, new int[]{1, 2, 3, 4, 5}, new int[]{100, 200, 300, 400, 500});
        System.out.println(cashier.getBill(new int[]{1, 2}, new int[]{1, 2})); // Output: 500.0
        System.out.println(cashier.getBill(new int[]{3}, new int[]{1})); // Output: 300.0
        System.out.println(cashier.getBill(new int[]{4, 5}, new int[]{1, 1})); // Output: 720.0 (20% discount applied)
    }
}