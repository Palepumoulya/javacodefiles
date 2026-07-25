import java.util.Scanner;
public class prg15{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int i,j;
        for(i = num;i>1;i--){
            for(j = 1;j<=num;j++){
                System.out.print(j);
            }
            System.out.println();
        }
	


}
}