public class Main {
    public static void main(String[] args) {
        printtext("Привет", 5);
    }

    public static void printtext(String text, int count) {
        for (int i = 0; i < count; i++) {
            System.out.println(text);
        }
    }
}