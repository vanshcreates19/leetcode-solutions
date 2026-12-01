class Solution {
    public int maxDepth(String s) {
        int depth=0;
        Stack<Character> st=new Stack<>();
        int i=0;
        while(i<s.length()-1){
            if(st.isEmpty()){
                if(s.charAt(i)=='('){
                    st.push(s.charAt(i));
                    i++;
                    depth=Math.max(depth,st.size());
                }
                else{
                    i++;
                }
            }
            else if(s.charAt(i)=='('){
                st.push(s.charAt(i));
                i++;
                depth=Math.max(depth,st.size());
            }
            else if(s.charAt(i)==')'){
                st.pop();
                i++;
            }
            else{
                i++;
            }
        }
        return depth;
    }
}