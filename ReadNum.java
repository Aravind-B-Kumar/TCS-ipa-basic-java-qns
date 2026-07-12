import java.util.Scanner;

public class ReadNum{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");

        int num = sc.nextInt();

        System.out.println("Entered number is " + num);

        sc.close();

    }

}

/*
Enter a number: 43
Entered number is 43
*/