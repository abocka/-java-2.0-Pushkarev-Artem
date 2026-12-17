public class Main {
    public static void main(String[] args) {
        System.out.println(checkSum(5, 5));
    }
    public static boolean checkSum(int a, int b){
        return a + b >= 10 && a + b <= 20;
    }
}