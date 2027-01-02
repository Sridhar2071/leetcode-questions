class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int sc = -1;
        
        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) {
                int num = s.charAt(i) - '0';
                
                if (num > max) {
                    sc = max;   
                    max = num;  
                } else if (num < max && num > sc) {
                    sc = num;   
                }
            }
        }
        
        return sc;
    }
}
