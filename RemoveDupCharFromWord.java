import java.util.*;

public class RemoveDupCharFromWord {
    static void method1(){
        Set<Character> letters = new LinkedHashSet<>();
        StringBuilder sb = new StringBuilder();
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter string: ");
        String st = sc.nextLine();
        

        for(char ch: st.toCharArray()){
            letters.add(ch);
        }
        
        for(char ch: letters){
            sb.append(ch);
        }
        
        System.out.println("Without repeating letters: " + sb.toString());


        sc.close();
    }

    static void method2(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String st = sc.nextLine();
        String res = "";

        for(char ch: st.toCharArray()){
            if(res.indexOf(ch) == -1 )
                res+=ch;
        }

        System.out.println("Without repeating letters: " + res);
        sc.close();
    }

    public static void main(String[] args) {
        method2();
    }

}
// or just do temp ="", then temp.indexOf( st.charAt(i)) == -1
// mayeb try with .contains() - but contains doesnt work for char datatype. better use .indexOf(..)==-1

/*
Enter string: experience
Without repeating letters: exprinc
*/