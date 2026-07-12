public class PrintVowelsAtStartOfWordInString {
    
    public static void main(String[] args) {
        
        String string = "Hello I am A Student"; // input
        String[] st = string.split(" ");
        String res = "";
        
        for( String s: st ){
            if ( "aeiou".contains( String.valueOf( s.toLowerCase().charAt(0) ) ) )
                res+=s.charAt(0);
        }

        System.out.println(res);
    }
}

// OUTPUT - IaA