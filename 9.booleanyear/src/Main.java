public class Main {
    public static void main(String[] args){
        System.out.println(year(2028));
    }
    public static boolean year(int a){
        if (a % 400 == 0) {
            return true;
        }
        if (a % 100 == 0){
            return false;
        }
        return a % 4 == 0;
    }
}