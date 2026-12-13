class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if (Character.isLetter(ch)) {
                sb.append(ch);
            }
            else {
                int digit = ch - '0';
                char cha =(char)(s.charAt(i-1) + digit);
                sb.append(cha);
            }
        }
        return sb.toString();
    }
}