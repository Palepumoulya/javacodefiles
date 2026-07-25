import java.util.Scanner;

public class prg5 {
public static void main(String args[]) {

Scanner sc = new Scanner(System.in);
System.out.println("enter num:");
int num1 = sc.nextInt();
System.out.println("enter num:");
int num2 = sc.nextInt();
System.out.println("enter num:");
int num3 = sc.nextInt();
int highest = 0;
if(num1 > highest){
highest = num1;
}if(num2 > highest){
highest = num2;
}if(num3 > highest){
highest = num3;
}
System.out.println("highest=:"+highest);
}
}

