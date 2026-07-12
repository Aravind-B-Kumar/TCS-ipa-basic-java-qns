import java.util.Scanner;

public class SpaceAndCharCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        char[] st = sc.nextLine().toCharArray();
        int sp=0,ch=0;
        
        for(char x: st){
            if(Character.isWhitespace(x)) sp++;
            if(Character.isAlphabetic(x)) ch++;
        }

        System.out.println("Number of Spaces: " + sp);
        System.out.println("Number of Characters: " + ch);

        sc.close();
    }
}

// OUTPUT
/*
Enter a string: Hi I am a Student
Number of Spaces: 4
Number of Characters: 13
*/