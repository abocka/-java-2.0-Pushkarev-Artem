public class Park {

    public class Rides {
        String namerides;
        String workrides;
        double price;

        public Rides(String namerides, String workrides, double price) {
            this.namerides = namerides;
            this.workrides = workrides;
            this.price = price;
        }
        public void printInfo(){
            System.out.println("Название: " + namerides + " " + "Время работы" + " " +  workrides + " " + "Цена" + " " + price);
        }
    }
}
