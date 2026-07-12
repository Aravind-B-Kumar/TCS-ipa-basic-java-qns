import java.util.Scanner;

public class LastCharOfEveryWordInString {
    // ignore digits and whitespaces
    // input : hey3 java Learners
    // output: as

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String[] st = sc.nextLine().split(" ");
        String res = "";

        for(String s:st){
            char ch = s.charAt(s.length()-1);
            if( Character.isAlphabetic(ch))
                res+=ch;
        }

        System.out.println(res);
        sc.close();
    }
}

// OUTPUT
/*

Enter a string: hey3 java Learners
as

Enter a string: helo1 how r you
wru

*/
