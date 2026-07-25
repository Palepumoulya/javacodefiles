import java.util.Scanner;
public class prg13{
public static void main(String args[]) {
Scanner sc = new Scanner(System.in);
System.out.println("enter num: ");
int num = sc.nextInt();
int i,j;
for(i=1;i<=num;i++){
for(j=1;j<=i;j++){
System.out.println(j+" ");
}//j++
System.out.println();
}//i++
}
}
