/*13)frequency
import java.util.Scanner;

public class prg29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        // Read array elements
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Number to find frequency
        int target = sc.nextInt();

        int freq = 0;

        // Count frequency
        for (int i = 0; i < n; i++) {
            if (arr[i] == target) {
                freq++;
            }
        }

        System.out.println("Frequency of " + freq);

        sc.close();
    }
}



//14)check for an element exist
import java.util.Scanner;

public class SearchElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        // Read array elements
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Element to search
        int key = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (arr[i] == key) {
                found = true;
                break;
            }
        }

        if (found)
            System.out.println("Element Found");
        else
            System.out.println("Element Not Found");

        sc.close();
    }
}


//15)first occurence of an element

import java.util.Scanner;

public class prg29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        // Read array
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int key = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (arr[i] == key) {
                System.out.println("First occurrence at index: " + i);
                found = true;
                break;      // Stop after finding the first occurrence
            }
        }

        if (!found) {
            System.out.println("Element not found");
        }

        sc.close();
    }
} 

//16)element not found

import java.util.Scanner;

public class SearchElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        // Read array elements
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Element to search
        int temp = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (arr[i] == temp) {
                found = true;
                break;
            }
        }

        if (found)
            System.out.println("Element Found");
        else
            System.out.println("Element Not Found");

        sc.close();
    }
}*/

import java.util.Scanner;
public class prg29{
public static void main(String[] args){
Scanner sc = new Scannner(System.in);
System.out.println("Enter a senntence: ");
int txt = sc.nextLine();
String word[] = txt.split(" ");
for(int i=txt.length()-1;i>=0;i++){
System.out.println(txt.charAt(i));
}
System.out.println();
}

 }




























