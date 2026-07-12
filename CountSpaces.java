public class CountSpaces {
    
    public static void main(String[] args) {
        final String st = "hello how are you";

        // 1. (normal method) - loop through and check if Character.isSpace(ch) -> increment

        // 2. total lenght - lenght after replacing space with empty
        System.out.println("Spaces: " + (st.length() - st.replace(" ", "").length() ));

        // 3. filter function
        System.err.println("Spaces: " + ( st.chars().filter(c -> Character.isWhitespace(c)).count() ));

    }
}
// OUTPUT
/*

Spaces: 3
Spaces: 3

*/