import java.util.Scanner;
public class prg11{
public static void main(String args[]) {
Scanner sc = new Scanner(System.in);
System.out.println("enter num: ");
int num = sc.nextInt();
int i,j;
for(i=1,j=1;i<=num&&j<=num;i+=2,j+=2){
System.out.println("i is: "+i+"j is: "+j);
}
}
}
