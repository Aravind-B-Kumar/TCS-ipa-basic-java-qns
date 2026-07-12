import java.util.Scanner;

public class CountSmallLetters {
    public static void main(String[] args) {
        int count = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string: ");
        char[] st = sc.nextLine().toCharArray();
        for(char c:st){
            if(Character.isLowerCase(c)){
                count++;
            }
        }
        System.out.println("Number of Lowercase charas: " + count);        
        sc.close();        
    }
}

// OUTPUT
/*
Enter string: 
GSkdsUhh
Number of Lowercase charas: 5


Enter string: 
AJS
Number of Lowercase charas: 0
*/