import javax.xml.crypto.dsig.keyinfo.KeyInfoFactory;

public class Car {
    private String brand;
    private String model;
    private int year;
    private double price;
    private int speed;

    public void showInfo() {
        System.out.println(brand);
        System.out.println(model);
    }
    public void start(){
        System.out.println("Car is starting");
    }
    public static void carInfo(){
        System.out.println("This is a Car");
    }
    public Car(){
    }
    public Car(String brand,String model,int year,double price,int,speed){
        this.brand=brand;
        this.model=model;
        this.year=year;
        this.price=price;
        this.speed=speed;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }
}

