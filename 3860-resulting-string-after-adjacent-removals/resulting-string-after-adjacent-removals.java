class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        int i=0;
        while(i<=s.length()-1){
            if(sb.length()==0){
                sb.append(s.charAt(i));
                i++;
            }
            else if(Math.abs(sb.charAt(sb.length()-1)-s.charAt(i))==1 || (Math.abs(sb.charAt(sb.length()-1)-s.charAt(i))==25)){
                sb.deleteCharAt(sb.length()-1);
                i++;
            }
            else{
                sb.append(s.charAt(i));
                i++;
            }
        }
        return sb.toString();
    }
}