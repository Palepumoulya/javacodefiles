import java.util.Scanner;
public class prg14{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int i,j;
        for(i = 1;i<num;i++){
            for(j = 1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
	for(i = num;i>=1;i--){
	for(j = 1;j<=i;j++){


	System.out.print(j);
}
    
	System.out.println();


}
}
}