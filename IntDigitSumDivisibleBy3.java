public class IntDigitSumDivisibleBy3 {
    public static void main(String[] args) {
        int num = 318;
        int sum = 0;
        for (char ch : String.valueOf(num).toCharArray()){
            sum += ch - '0';
        }

        if((sum%3==0)) System.out.println("True");
        else System.out.println("False");
    }    
}

// True