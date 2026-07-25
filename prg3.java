import java.util.Scanner;

public class prg3 {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        char ch = sc.next().charAt(0);

        if (ch >= 65 && ch <= 90) {
            System.out.println("Capital Letter");
        }
        else if (ch >= 97 && ch <= 122) {
            System.out.println("Small Letter");
        }
        else if (ch >= 48 && ch <= 57) {
            System.out.println("Number");
        }
        else if (ch >= 33 && ch <= 47) {
            System.out.println("Symbol");
        }
        else {
            System.out.println("Other Character");
        }
    }
}