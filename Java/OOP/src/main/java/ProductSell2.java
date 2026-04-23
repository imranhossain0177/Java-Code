public class ProductSell2 {
    public static int vat = 15; // static property, class level

    public int getPrice(int price){
        price += (price * vat / 100);
        return price;
    }

    public static void main(String[] args){
        ProductSell shirt = new ProductSell();
        int totalPrice = shirt.getPrice(100);
        System.out.println(totalPrice);
        System.out.println(ProductSell.vat); // static property access class থেকে
    }
}
//Static property → object ছাড়া class name দিয়ে access করা যায়
