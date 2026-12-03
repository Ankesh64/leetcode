class Solution {
    public String reverseWords(String s) {
        StringBuilder sb = new StringBuilder("");
        int j=s.length()-1;
        for(int i=s.length()-1; i>=0; i--){
            if(s.charAt(i)==' '){
                if(i<j && s.charAt(j) != ' '){
                    sb.append(s.substring(i+1,j+1));
                    sb.append(' ');
                }
                j=i-1;
            }
            
        }
        sb.append(s.substring(0, j + 1));
        return sb.toString().trim();
    }
}