import java.util.Scanner;

public class prg6 {
public static void main(String args[]) {

Scanner sc = new Scanner(System.in);
System.out.println("enter letter:");
char ch = sc.next().charAt(0);
switch(ch){
case 'a':
case 'e':
case 'i':
case 'o':
case 'u':
case 'A':
case 'E':
case 'I':
case 'O':
case 'U':
System.out.println("vowels="+ch);
break;
default:
System.out.println("not vowels="+ch);

}
}
}

