import java.util.Scanner;

public class prg7 {
public static void main(String args[]) {

Scanner sc = new Scanner(System.in);
System.out.println("enter letter:");
char ch = sc.next().charAt(0);
switch(ch){
case 'April':
System.out.println("summer");
break;

case 'november':
System.out.println("winter");
break;

case 'july':
System.out.println("rainy");
break;

case 'march':
System.out.println("spring");
break;

default:
System.out.println("invalid");

}
}
}

