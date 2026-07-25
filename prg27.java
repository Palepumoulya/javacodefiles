import java.util.Scanner;

public class prg27{
    public static void main(String[] args) throws java.lang.Exception {

        Scanner sc = new Scanner(System.in);

        int no = sc.nextInt();
        int num = 1;

        int arr1[][][] = new int[no][no][no];
        int arr2[][][] = new int[no][no][no];
        int arr3[][][] = new int[no][no][no];
        for (int m = 0; m < no; m++) {
            System.out.println("Matrix " + (m + 1) + ":");

            for (int i = 0; i < no; i++) {
                for (int j = 0; j < no; j++) {
                    arr1[m][i][j] = num++;
                    System.out.print(arr1[m][i][j] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }

        sc.close();
    }
}