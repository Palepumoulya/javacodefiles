import java.util.Scanner;

public class prg27{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int evenCount = 0;
        int oddCount = 0;

        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();

            if (num % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        System.out.println("even values="+evenCount);
        System.out.println("odd Values="+oddCount);

        sc.close();
    }
}