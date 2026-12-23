public class Product {
    String name;
    String date;
    String producer;
    String country;
    double price;
    boolean status;

    public Product(String name, String date, String producer, String country, double price, boolean status) {

        this.name = name;
        this.date = date;
        this.producer = producer;
        this.country = country;
        this.price = price;
        this.status = status;
    }

    public void printInfo() {
        System.out.println("Товар :" + name + " " + date + " " + producer + " " + country+ " " + "Цена: " + price + " " + status);
    }
}