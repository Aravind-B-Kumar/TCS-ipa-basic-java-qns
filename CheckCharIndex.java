import java.util.Scanner;

public class CheckCharIndex {
    public static void main(String[] args) {

        int pos = -1;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String st = sc.nextLine();

        System.out.print("Enter char to be checked: ");
        char c = sc.next().charAt(0);

        for (int i = 0; i< st.length(); i++){
            if (st.charAt(i)==c){
                pos = i;
            }
        }
        
        if (pos==-1){
            System.out.println("Char not found");
        } else{
            System.out.println("Char found at index "+pos);
        }

        sc.close();        

    }
}

//  OUTPUT
/*
Enter a string: Xplore
Enter char to be checked: z
Char not found
*/