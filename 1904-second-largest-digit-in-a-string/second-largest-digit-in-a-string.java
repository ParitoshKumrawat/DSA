class Solution {
    public int secondHighest(String s) {
        int largest = Integer.MIN_VALUE;
        int secLargest = Integer.MIN_VALUE;

        for(char ch: s.toCharArray()){
            if(Character.isDigit(ch)){
                int digit = ch - '0';

                if(digit > largest){
                    secLargest = largest;
                    largest = digit;
                }else if(digit > secLargest && digit != largest){
                    secLargest = digit;
                }
            }
        }

        if(secLargest == Integer.MIN_VALUE){
            return -1;
        }

        return secLargest;
    }
}