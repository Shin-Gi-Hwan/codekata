class Solution {
    boolean solution(String s) {
        boolean answer = true;
        char[] x = new char[s.length()];
        int ptr = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                x[ptr++] = c; 
            }
            
            if (c == ')') {
                if (ptr <= 0) {
                    return false;
                }
                --ptr;
            }
        }
        
        if (ptr != 0) {
            return false;
        }
        return answer;
    }
}