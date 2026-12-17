public class Main {
    public static void main(String[] args) {
        checkNumber(-200);
    }

    public static void checkNumber(int a) {
        if (a >= 0){
            System.out.println("Положительное");
        }else{
            System.out.println("Отрицательное");
        }
    }
}