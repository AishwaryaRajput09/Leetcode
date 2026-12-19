class Solution {
    public boolean isPrefixString(String s, String[] words) {
        if(words.length == 1 && words[0].equals(s)) return true;
        String temp = "";
        for(String st: words){
            if(temp.trim().equals(s)){
                return true;
            }else{
                temp += st;
            }
        }
        if(temp.equals(s)) return true;
        return false;
    }
}