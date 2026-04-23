
class Dress {
    private String brand; // private → direct access not allowed
    private String color;
    private String size;

    // Getter & Setter methods
    public String getBrand(){ return brand; }
    public void setBrand(String brand){ this.brand = brand; }

    public String getColor(){ return color; }
    public void setColor(String color){ this.color = color; }

    public String getSize(){ return size; }
    public void setSize(String size){ this.size = size; }

    // Method with encapsulated calculation
    public int getPrice(int price, int discount){
        return price - (price * discount / 100);
    }
}
//Encapsulation → class data protect করা, getter/setter ব্যবহার করা