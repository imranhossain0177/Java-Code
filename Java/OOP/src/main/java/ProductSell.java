public class ProductSell {
    public int vat; // property define

    // Constructor with parameter
    public ProductSell(int vat){
        this.vat = vat; // this.vat refers to class property
    }

    // method to calculate price including VAT
    public int getPrice(int price){
        price += (price * vat / 100); // VAT add
        return price; // return final price
    }

    public static void main(String[] args){
        ProductSell shirt = new ProductSell(15); // object with vat=15%
        int totalPrice = shirt.getPrice(100); // call getPrice method
        System.out.println(totalPrice); // print total price
    }
}
//this → class property access করার জন্য
//Constructor → object initialize করার জন্য