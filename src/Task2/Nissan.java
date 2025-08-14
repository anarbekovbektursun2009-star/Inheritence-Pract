package Task2;

public class Nissan extends AutoSalon{
    private String model;
    private int price;
    private String color;
    private int vypusk;


    public Nissan () {
    }
    public Nissan(String name, String address, String country, int numberCar, String model, int price, String color, int vypusk) {
        super(name, address, country, numberCar);
        this.model = model;
        this.price = price;
        this.color = color;
        this.vypusk = vypusk;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getVypusk() {
        return vypusk;
    }

    public void setVypusk(int vypusk) {
        this.vypusk = vypusk;
    }

    public void getInfo(){
        System.out.println(
                "Model: "+model+"\n"+
                        "Price: "+price+"\n"+
                        "Color: "+color+"\n"+
                        "Vypusk: "+vypusk+"\n"+
                        "Number Car in autosalon "+getName()+": "+getNumberCar()+"\n");
    }
}
