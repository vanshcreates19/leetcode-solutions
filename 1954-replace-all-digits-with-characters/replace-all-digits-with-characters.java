class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder(s);
        for(int i=0;i<sb.length();i++){
            if(Character.isDigit(sb.charAt(i))){
                sb.setCharAt(i,(char)(sb.charAt(i-1)+(sb.charAt(i)-'0')%26));
            }
        }
       return sb.toString();
    }
}