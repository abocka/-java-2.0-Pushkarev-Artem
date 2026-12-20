package ReLesson_2;

public class Main {
    public static void main(String[] args){
        printThreeWords();
        checkSumSign();
        printColor();
        compareNumber();
        System.out.println(twovalue(5, 5));
        Number(-200);
        System.out.println(booleannumber(-4));
        printtext("Привет", 5);
        System.out.println(year(2028));
        Arr();
        IntArr100();
        IntArr6();
        NewInt();
        Len(2, 3);
    }
    public static void printThreeWords() {
        System.out.println("Orange, Banana, Apple");
    }
    public static void checkSumSign() {
        int a = 2, b = -3;
        if ((a + b) >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }
    public static void printColor() {
        int value = 0;
        if (value <= 0) {
            System.out.println("Красный");
        }
        else if (value <= 100) {
            System.out.println("Желтый");
        }
        else {
            System.out.println("Зеленый");
        }
    }
    public static void compareNumber() {
        int a = -6, b = 6;
        if (a >= b) {
            System.out.println("a >= b");
        }
        else {
            System.out.println("a < b");
        }
    }
    public static boolean twovalue(int a, int b){
        return a + b >= 10 && a + b <= 20;
    }
    public static void Number(int a) {
        if (a >= 0){
            System.out.println("Положительное");
        }else{
            System.out.println("Отрицательное");
        }
    }
    public static boolean booleannumber(int a){
        return a < 0;
    }
    public static void printtext(String text, int count) {
        for (int i = 0; i < count; i++) {
            System.out.println(text);
        }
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
    public static void Arr() {
        int[] arr = {1, 1, 0, 1, 0, 1,};
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 1) {
                arr[i] = 0;
            } else {
                arr[i] = 1;
            }
        }
        for (int i = 0; i < arr.length; i++){
            System.out.println(arr[i] + " ");
        }
    }
    public static void IntArr100() {
        int[] arr = new int[100];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i + 1;
            System.out.println(arr[i]);
        }
    }
    public static void IntArr6(){
        int[] arr = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};{
            for (int i = 0; i < arr.length; i++){
                if (arr[i] < 6){
                    arr[i] = arr[i] * 2;
                }
                System.out.println(arr[i]);
            }
        }
    }
    public static void NewInt(){
        int counter = 1;
        int [][] arr = new int [9][9];
        for (int i = 0; i < arr.length; i++){
            for (int j = 0; j < arr.length; j++){
                arr[i][j] = counter;
                if (i == j){
                    arr[i][j] = 1;
                }
                System.out.printf("%4d", arr[i][j]);
                counter++;
            }
            System.out.println();
        }
    }
    public static void Len(int len, int initialValue) {
        int[] arr = new int[len];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = initialValue;
            System.out.println(arr[i]);
        }
    }
}
