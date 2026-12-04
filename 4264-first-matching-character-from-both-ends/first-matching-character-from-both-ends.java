class Solution {
    public int firstMatchingIndex(String s) {
        int smallIndex = 0;
        int n = s.length();
        if(n == 1) return 0;
        for(int i = 0; i <n; i++){
            for(int j = i; j < n ;j++){
                if(s.charAt(i) == s.charAt(n-i-1)){
                    return i;
                }
            }
        }
        return -1;
    }
}