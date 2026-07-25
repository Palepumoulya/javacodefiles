Question 1: Reverse a String

Problem:
Reverse the given string.

Input

Java

Output

avaJ
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a String : ");
        String str = sc.nextLine();

        for (int i = str.length() - 1; i >= 0; i--) {
            System.out.print(str.charAt(i));
        }
    }
}
--------------------------------------------------------------------------------------------
Question 2: Check Palindrome String

Problem:
Check whether the given string is a palindrome.

Input

madam

Output

Palindrome
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a String : ");
        String str = sc.nextLine();

        String reverse = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reverse += str.charAt(i);
        }

        if (str.equals(reverse))
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}

--------------------------------------------------------------------------------------------
Question 3: Count Vowels and Consonants

Problem:
Count the number of vowels and consonants.

Input

Java

Output

Vowels : 2
Consonants : 2
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a String : ");
        String str = sc.nextLine().toLowerCase();

        int vowels = 0;
        int consonants = 0;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch >= 'a' && ch <= 'z') {

                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
                    vowels++;
                else
                    consonants++;
            }
        }

        System.out.println("Vowels      : " + vowels);
        System.out.println("Consonants  : " + consonants);
    }
}

--------------------------------------------------------------------------------------------
Question 4: Count Uppercase and Lowercase Letters

Input

JaVa

Output

Uppercase : 2
Lowercase : 2
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        int upper = 0;
        int lower = 0;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch >= 'A' && ch <= 'Z')
                upper++;

            else if (ch >= 'a' && ch <= 'z')
                lower++;
        }

        System.out.println("Uppercase : " + upper);
        System.out.println("Lowercase : " + lower);
    }
}

--------------------------------------------------------------------------------------------
Question 5: Count Digits, Letters and Special Characters

Input

Java123@#

Output

Letters : 4
Digits : 3
Special Characters : 2
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        int letters = 0;
        int digits = 0;
        int special = 0;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z'))
                letters++;

            else if (ch >= '0' && ch <= '9')
                digits++;

            else
                special++;
        }

        System.out.println("Letters : " + letters);
        System.out.println("Digits : " + digits);
        System.out.println("Special Characters : " + special);
    }
}

--------------------------------------------------------------------------------------------
Question 6: Toggle Case

Input

Java ProGram

Output

jAVA pROgRAM
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch >= 'A' && ch <= 'Z')
                System.out.print((char)(ch + 32));

            else if (ch >= 'a' && ch <= 'z')
                System.out.print((char)(ch - 32));

            else
                System.out.print(ch);
        }
    }
}

--------------------------------------------------------------------------------------------
Question 7: Reverse the Sentence

Input

Java is Easy

Output

Easy is Java
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String sentence = sc.nextLine();

        String[] words = sentence.split(" ");

        for (int i = words.length - 1; i >= 0; i--) {
            System.out.print(words[i] + " ");
        }
    }
}

--------------------------------------------------------------------------------------------
Question 8: Reverse Only Each Word

Input

Java is Easy

Output

avaJ si ysaE
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String sentence = sc.nextLine();

        String[] words = sentence.split(" ");

        for (int i = 0; i < words.length; i++) {

            for (int j = words[i].length() - 1; j >= 0; j--) {
                System.out.print(words[i].charAt(j));
            }

            System.out.print(" ");
        }
    }
}

--------------------------------------------------------------------------------------------
Question 9: Longest and Shortest Word

Input

Java is very Easy Programming

Output

Longest Word : Programming
Shortest Word : is
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String sentence = sc.nextLine();

        String[] words = sentence.split(" ");

        String longest = words[0];
        String shortest = words[0];

        for (int i = 1; i < words.length; i++) {

            if (words[i].length() > longest.length())
                longest = words[i];

            if (words[i].length() < shortest.length())
                shortest = words[i];
        }

        System.out.println("Longest Word  : " + longest);
        System.out.println("Shortest Word : " + shortest);
    }
}

--------------------------------------------------------------------------------------------
Question 10: Convert to Proper Case

Input

java is easy

Output

Java Is Easy
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String sentence = sc.nextLine().toLowerCase();

        String[] words = sentence.split(" ");

        for (int i = 0; i < words.length; i++) {

            String proper =
                    words[i].substring(0, 1).toUpperCase() +
                    words[i].substring(1);

            System.out.print(proper + " ");
        }
    }
}

--------------------------------------------------------------------------------------------
Question 11: Check Anagram

Problem:
Check whether two strings are anagrams.

Input

listen
silent

Output

Anagram
import java.util.Scanner;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First String : ");
        String str1 = sc.nextLine().toLowerCase();

        System.out.print("Enter Second String : ");
        String str2 = sc.nextLine().toLowerCase();

        if (str1.length() != str2.length()) {
            System.out.println("Not Anagram");
            return;
        }

        char[] a = str1.toCharArray();
        char[] b = str2.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        if (Arrays.equals(a, b))
            System.out.println("Anagram");
        else
            System.out.println("Not Anagram");
    }
}

--------------------------------------------------------------------------------------------
Question 12: Remove Duplicate Characters

Input

programming

Output

progamin
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        String result = "";

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (result.indexOf(ch) == -1) {
                result += ch;
            }
        }

        System.out.println(result);
    }
}

--------------------------------------------------------------------------------------------
Question 13: Find Duplicate Characters

Input

programming

Output

Duplicate Characters :
r
g
m
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        System.out.println("Duplicate Characters :");

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (str.indexOf(ch) != str.lastIndexOf(ch)
                    && str.indexOf(ch) == i) {

                System.out.println(ch);
            }
        }
    }
}

--------------------------------------------------------------------------------------------
Question 14: Character Frequency

Input

banana

Output

b : 1
a : 3
n : 2
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (str.indexOf(ch) == i) {

                int count = 0;

                for (int j = 0; j < str.length(); j++) {

                    if (str.charAt(j) == ch)
                        count++;
                }

                System.out.println(ch + " : " + count);
            }
        }
    }
}

--------------------------------------------------------------------------------------------
Question 15: First Non-Repeated Character

Input

swiss

Output
w
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (str.indexOf(ch) == str.lastIndexOf(ch)) {

                System.out.println(ch);
                break;
            }
        }
    }
}

--------------------------------------------------------------------------------------------
Question 16: Count Words

Input

Java is easy

Output

Words : 3
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Sentence : ");

        String sentence = sc.nextLine();

        String[] words = sentence.split(" ");

        System.out.println("Words : " + words.length);
    }
}

--------------------------------------------------------------------------------------------
Question 17: Replace Spaces with '-'

Input

Java is Easy

Output

Java-is-Easy
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        System.out.println(str.replace(' ','-'));
    }
}

--------------------------------------------------------------------------------------------
Question 18: Remove All Spaces

Input

Java is Easy

Output

JavaisEasy
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        System.out.println(str.replace(" ",""));
    }
}

--------------------------------------------------------------------------------------------
Question 19: Basic Email Validation

Input

student@gmail.com

Output

Valid Email
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String email = sc.nextLine();

        if (email.contains("@") && email.contains(".")) {
            System.out.println("Valid Email");
        }
        else {
            System.out.println("Invalid Email");
        }
    }
}

--------------------------------------------------------------------------------------------
Question 20: Username Generator

Input

Arun Kumar

Output

arunkumar
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();

        String username = name.toLowerCase();

        username = username.replace(" ","");

        System.out.println(username);
    }
} 

--------------------------------------------------------------------------------------------

Question 21: Print Each Word on a New Line

Problem:
Print every word of the sentence on a separate line.

Input

Java is Easy

Output

Java
is
Easy
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Sentence : ");
        String sentence = sc.nextLine();

        String[] words = sentence.split(" ");

        for (int i = 0; i < words.length; i++) {
            System.out.println(words[i]);
        }
    }
}

--------------------------------------------------------------------------------------------
Question 22: Count Characters (Without Spaces)

Problem:
Count only the characters, excluding spaces.

Input

Java is Easy

Output

Characters : 10
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Sentence : ");
        String sentence = sc.nextLine();

        int count = 0;

        for (int i = 0; i < sentence.length(); i++) {

            if (sentence.charAt(i) != ' ') {
                count++;
            }
        }

        System.out.println("Characters : " + count);
    }
}

--------------------------------------------------------------------------------------------
Question 23: Remove All Vowels

Input

Java Programming

Output

Jv Prgrmmng
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        String result = "";

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if ("AEIOUaeiou".indexOf(ch) == -1) {
                result += ch;
            }
        }

        System.out.println(result);
    }
}

--------------------------------------------------------------------------------------------
Question 24: Remove All Digits

Input

Java123Easy45

Output

JavaEasy
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        String result = "";

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (!(ch >= '0' && ch <= '9')) {
                result += ch;
            }
        }

        System.out.println(result);
    }
}

--------------------------------------------------------------------------------------------
Question 25: Reverse Alternate Words

Input

Java is Very Easy

Output

avaJ is yreV Easy
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String sentence = sc.nextLine();

        String[] words = sentence.split(" ");

        for (int i = 0; i < words.length; i++) {

            if (i % 2 == 0) {

                for (int j = words[i].length() - 1; j >= 0; j--) {
                    System.out.print(words[i].charAt(j));
                }

            } else {

                System.out.print(words[i]);

            }

            System.out.print(" ");
        }
    }
}

--------------------------------------------------------------------------------------------
Question 26: String Compression

Input

aaabbcccc

Output

a3b2c4
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        int count = 1;

        for (int i = 0; i < str.length(); i++) {

            if (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) {

                count++;

            } else {

                System.out.print(str.charAt(i));
                System.out.print(count);

                count = 1;
            }
        }
    }
}

--------------------------------------------------------------------------------------------
Question 27: Check Rotation of Strings

Input

abcd
cdab

Output

Rotation
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str1 = sc.nextLine();
        String str2 = sc.nextLine();

        String temp = str1 + str1;

        if (temp.contains(str2))
            System.out.println("Rotation");
        else
            System.out.println("Not Rotation");
    }
}

--------------------------------------------------------------------------------------------
Question 28: Compare Two Strings Without equals()

Input

Java
Java

Output

Equal
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        if (s1.length() != s2.length()) {

            System.out.println("Not Equal");
            return;
        }

        boolean same = true;

        for (int i = 0; i < s1.length(); i++) {

            if (s1.charAt(i) != s2.charAt(i)) {
                same = false;
                break;
            }
        }

        if (same)
            System.out.println("Equal");
        else
            System.out.println("Not Equal");
    }
}

--------------------------------------------------------------------------------------------
Question 29: Print Characters One by One

Input

JAVA

Output

J
A
V
A
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        for (int i = 0; i < str.length(); i++) {
            System.out.println(str.charAt(i));
        }
    }
}

--------------------------------------------------------------------------------------------
Question 30: Count a Particular Character

Problem:
Count how many times a given character appears in a string.

Input

Programming
m

Output

Count : 2
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter String : ");
        String str = sc.nextLine();

        System.out.print("Enter Character : ");
        char search = sc.next().charAt(0);

        int count = 0;

        for (int i = 0; i < str.length(); i++) {

            if (str.charAt(i) == search) {
                count++;
            }
        }

        System.out.println("Count : " + count);
    }
}

--------------------------------------------------------------------------------------------
Question 31: Check Pangram

Problem:
Check whether the given sentence contains all 26 English alphabets.

Input

The quick brown fox jumps over the lazy dog

Output

Pangram
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Sentence : ");
        String str = sc.nextLine().toLowerCase();

        boolean pangram = true;

        for (char ch = 'a'; ch <= 'z'; ch++) {

            if (str.indexOf(ch) == -1) {
                pangram = false;
                break;
            }
        }

        if (pangram)
            System.out.println("Pangram");
        else
            System.out.println("Not Pangram");
    }
}

--------------------------------------------------------------------------------------------
Question 32: Check Isogram

Problem:
Check whether all letters are unique.

Input

lamp

Output

Isogram
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine().toLowerCase();

        boolean isogram = true;

        for (int i = 0; i < str.length(); i++) {

            if (str.indexOf(str.charAt(i)) != str.lastIndexOf(str.charAt(i))) {
                isogram = false;
                break;
            }
        }

        if (isogram)
            System.out.println("Isogram");
        else
            System.out.println("Not Isogram");
    }
}

--------------------------------------------------------------------------------------------
Question 33: Print ASCII Value of Each Character

Input

JAVA

Output

J : 74
A : 65
V : 86
A : 65
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            System.out.println(ch + " : " + (int) ch);
        }
    }
}

--------------------------------------------------------------------------------------------
Question 34: Find First and Last Occurrence of a Character

Input

Programming
g

Output

First Occurrence : 3
Last Occurrence : 10
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter String : ");
        String str = sc.nextLine();

        System.out.print("Enter Character : ");
        char ch = sc.next().charAt(0);

        System.out.println("First Occurrence : " + str.indexOf(ch));
        System.out.println("Last Occurrence : " + str.lastIndexOf(ch));
    }
}

--------------------------------------------------------------------------------------------
Question 35: Remove a Specific Character

Input

Java Programming
a

Output

Jv Progrmming
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter String : ");
        String str = sc.nextLine();

        System.out.print("Character to Remove : ");
        char remove = sc.next().charAt(0);

        String result = "";

        for (int i = 0; i < str.length(); i++) {

            if (str.charAt(i) != remove) {
                result += str.charAt(i);
            }
        }

        System.out.println(result);
    }
}

--------------------------------------------------------------------------------------------
Question 36: Replace a Specific Character

Input

Java
a
o

Output

Jovo
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter String : ");
        String str = sc.nextLine();

        System.out.print("Character to Replace : ");
        char oldChar = sc.next().charAt(0);

        System.out.print("New Character : ");
        char newChar = sc.next().charAt(0);

        System.out.println(str.replace(oldChar, newChar));
    }
}

--------------------------------------------------------------------------------------------
Question 37: Count Words Starting with a Vowel

Input

Apple is an Orange Elephant

Output

Count : 4
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String sentence = sc.nextLine().toLowerCase();

        String[] words = sentence.split(" ");

        int count = 0;

        for (int i = 0; i < words.length; i++) {

            char ch = words[i].charAt(0);

            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {

                count++;
            }
        }

        System.out.println("Count : " + count);
    }
}

--------------------------------------------------------------------------------------------
Question 38: Check Whether a String Contains Only Digits

Input

123456

Output

Only Digits
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        boolean digits = true;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (!(ch >= '0' && ch <= '9')) {
                digits = false;
                break;
            }
        }

        if (digits)
            System.out.println("Only Digits");
        else
            System.out.println("Contains Other Characters");
    }
}

--------------------------------------------------------------------------------------------
Question 39: Check Whether a String Contains Only Alphabets

Input

Java

Output

Only Alphabets
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        boolean letters = true;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (!((ch >= 'A' && ch <= 'Z') ||
                  (ch >= 'a' && ch <= 'z'))) {

                letters = false;
                break;
            }
        }

        if (letters)
            System.out.println("Only Alphabets");
        else
            System.out.println("Contains Other Characters");
    }
}

--------------------------------------------------------------------------------------------
Question 40: Find the Largest Word Without Using split()

Input

Java is Very Easy Programming

Output

Largest Word : Programming
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String sentence = sc.nextLine() + " ";

        String word = "";
        String largest = "";

        for (int i = 0; i < sentence.length(); i++) {

            char ch = sentence.charAt(i);

            if (ch != ' ') {

                word += ch;

            } else {

                if (word.length() > largest.length()) {
                    largest = word;
                }

                word = "";
            }
        }

        System.out.println("Largest Word : " + largest);
    }
}
 

--------------------------------------------------------------------------------------------
Question 41: Count Palindrome Words in a Sentence

Problem:
Count how many words in a sentence are palindromes.

Input

madam java level radar

Output

Palindrome Words : 3
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Sentence : ");
        String sentence = sc.nextLine();

        String[] words = sentence.split(" ");

        int count = 0;

        for (int i = 0; i < words.length; i++) {

            String reverse = "";

            for (int j = words[i].length() - 1; j >= 0; j--) {
                reverse += words[i].charAt(j);
            }

            if (words[i].equalsIgnoreCase(reverse)) {
                count++;
            }
        }

        System.out.println("Palindrome Words : " + count);
    }
}

--------------------------------------------------------------------------------------------
Question 42: Print Words with Even Length

Input

Java is very Easy Programming

Output

Java
is
Easy
Programming
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String sentence = sc.nextLine();

        String[] words = sentence.split(" ");

        for (int i = 0; i < words.length; i++) {

            if (words[i].length() % 2 == 0) {
                System.out.println(words[i]);
            }
        }
    }
}

--------------------------------------------------------------------------------------------
Question 43: Print Words with Odd Length

Input

Java is very Easy Programming

Output

very
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String sentence = sc.nextLine();

        String[] words = sentence.split(" ");

        for (int i = 0; i < words.length; i++) {

            if (words[i].length() % 2 != 0) {
                System.out.println(words[i]);
            }
        }
    }
}

--------------------------------------------------------------------------------------------
Question 44: Find the Second Longest Word

Input

Java is very Easy Programming Language

Output

Second Longest Word : Language
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String sentence = sc.nextLine();

        String[] words = sentence.split(" ");

        String longest = "";
        String second = "";

        for (int i = 0; i < words.length; i++) {

            if (words[i].length() > longest.length()) {

                second = longest;
                longest = words[i];

            } else if (words[i].length() > second.length()
                    && !words[i].equals(longest)) {

                second = words[i];
            }
        }

        System.out.println("Second Longest Word : " + second);
    }
}

--------------------------------------------------------------------------------------------
Question 45: Check Whether Two Sentences Are Equal

Input

Java is Easy
Java is Easy

Output

Equal
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        if (s1.equals(s2))
            System.out.println("Equal");
        else
            System.out.println("Not Equal");
    }
}

--------------------------------------------------------------------------------------------
Question 46: Reverse Alternate Characters

Input

PROGRAM

Output

P O R M
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        for (int i = 0; i < str.length(); i += 2) {

            System.out.print(str.charAt(i) + " ");
        }
    }
}

--------------------------------------------------------------------------------------------
Question 47: Find the Most Frequent Character

Input

banana

Output

Most Frequent Character : a
Count : 3
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        char result = ' ';
        int max = 0;

        for (int i = 0; i < str.length(); i++) {

            int count = 0;

            for (int j = 0; j < str.length(); j++) {

                if (str.charAt(i) == str.charAt(j)) {
                    count++;
                }
            }

            if (count > max) {

                max = count;
                result = str.charAt(i);
            }
        }

        System.out.println("Most Frequent Character : " + result);
        System.out.println("Count : " + max);
    }
}

--------------------------------------------------------------------------------------------
Question 48: Generate Initials from a Full Name

Input

Vijaya Nagarajan Kumar

Output

V.N.K
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();

        String[] words = name.split(" ");

        for (int i = 0; i < words.length; i++) {

            System.out.print(words[i].charAt(0));

            if (i != words.length - 1)
                System.out.print(".");
        }
    }
}

--------------------------------------------------------------------------------------------
Question 49: Hide Email Address

Input

student@gmail.com

Output

stu*****@gmail.com
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String email = sc.nextLine();

        int index = email.indexOf("@");

        String hidden = email.substring(0, 3);

        for (int i = 3; i < index; i++) {
            hidden += "*";
        }

        hidden += email.substring(index);

        System.out.println(hidden);
    }
}

--------------------------------------------------------------------------------------------
Question 50: Hide Mobile Number

Input

9876543210

Output

******3210
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String mobile = sc.nextLine();

        String hidden = "";

        for (int i = 0; i < mobile.length() - 4; i++) {
            hidden += "*";
        }

        hidden += mobile.substring(mobile.length() - 4);
        System.out.println(hidden);
    }
}
============================================================================================
