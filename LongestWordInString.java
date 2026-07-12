public class LongestWordInString {
    //  if two words have same lenght - keep the first word
    public static void main(String[] args) {
        String str = "Java is a powerful programming language";
        String longest="";

        for (String st: str.split(" ")){
            if (st.length()>longest.length()) longest = st;
        }
        
        System.out.println(longest);

    }
}


// OUTPUT - programming