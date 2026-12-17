public class Main {
    public static void main(String[] args){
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
}