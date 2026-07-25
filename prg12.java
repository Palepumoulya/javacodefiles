import java.util.Scanner;
public class prg12{
public static void main(String args[]) {
Scanner sc = new Scanner(System.in);
System.out.println("enter num: ");
int num = sc.nextInt();
int i;
for(i=1;i<=10;i++){
System.out.println(num +"x" + i + "="+ num*i);
}
}
}
