public class Main {

    public static void main(String[] args) {
        Product product1 = new Product("Сырок" , "10.01.10", "ООО Сырок", "Польша", 100.0, true);
        product1.printInfo();

        Product[] productsArray = new Product[5];
        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025", "Samsung Corp.", "Korea", 5599, true);
        productsArray[1] = new Product("iPhone 16 Pro Max","20.09.2024","Apple Inc","Китай",5499.0,false);
        productsArray[2] = new Product("Xiaomi 15 Ultra","27.02.2025","Xiaomi Corporation","Китай",4299.0,false);
        productsArray[3] = new Product("Google Pixel 9 Pro","22.08.2024","Google LLC","Вьетнам",3899.0,false);
        productsArray[4] = new Product("OnePlus 13","07.01.2025","OnePlus Technology","Китай",3499.0,false);
        for (int i = 0; i < productsArray.length; i++ ) {
            productsArray[i].printInfo();
        }

        Park park = new Park();
        Park.Rides rides1 = park.new Rides("Карусель", "12:00 - 18:00", 200);
        Park.Rides rides2 = park.new Rides("Медуза", "12:00 - 18:00", 150);
        rides1.printInfo();
        rides2.printInfo();
    }
}
