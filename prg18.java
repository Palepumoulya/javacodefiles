import java.util.Scanner;
public class prg18{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = 7;
        int a = 65;
        for(int i = 1;i<=num;i++){
            for(int j = 1;j<=i;j++){
                System.out.print((char)a++);
            }
            System.out.println();
        }
	

}}