public class PrintCharAtOddIndex {
    public static void method1() {
        String st = "Management";
        String res = "";
        for ( int i = 0; i<st.length(); i++ ){
            if (i%2==1)
                res+=st.charAt(i);
        }
        System.out.println(res);
    }

    static void method2(){
        String st = "Management";
        String res = "";
        for ( int i = 1; i<st.length(); i+=2 ){
            res+=st.charAt(i);
        }
        System.out.println(res);
    }

    public static void main(String[] args) {
        method2();
    }
}

// OUTPUT - aaeet