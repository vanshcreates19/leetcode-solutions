class Solution {
    public String addBinary(String a, String b) {
        int i=a.length()-1;
        int j=b.length()-1;
        StringBuilder sb=new StringBuilder();
        int carry=0;
        while(i>=0 && j>=0){
            if(a.charAt(i)=='1' && b.charAt(j)=='1'){
                if(carry==1){
                    sb.insert(0,'1');
                }
                else{
                    sb.insert(0,'0');
                }
                carry=1;
                i--;
                j--;
            }
            else if(a.charAt(i)=='0' && b.charAt(j)=='0'){
                if(carry==1){
                    sb.insert(0,'1');
                }
                else{
                    sb.insert(0,'0');
                }
                carry=0;
                i--;
                j--;
            }
            else{
                if(carry==1){
                    sb.insert(0,'0');
                    carry=1;
                }
                else{
                    sb.insert(0,'1');
                }
                i--;
                j--;
            }
        }
        if(i<0 && j<0){
            if(carry==1){
                sb.insert(0,'1');
            }
            return sb.toString();
        }
        else if(i>=0 && j<0){
            while(i>=0){
                if(carry==1){
                    if(a.charAt(i)=='1'){
                        sb.insert(0,'0');
                        carry=1;
                    }
                    else{
                        sb.insert(0,'1');
                        carry=0;
                    }
                    i--;
                }
                else{
                     if(a.charAt(i)=='1'){
                        sb.insert(0,'1');
                        carry=0;
                    }
                    else{
                        sb.insert(0,'0');
                        carry=0;
                    }
                    i--;
                }
            }
        }
        else{
             while(j>=0){
                if(carry==1){
                    if(b.charAt(j)=='1'){
                        sb.insert(0,'0');
                        carry=1;
                    }
                    else{
                        sb.insert(0,'1');
                        carry=0;
                    }
                    j--;
                }
                else{
                     if(b.charAt(j)=='1'){
                        sb.insert(0,'1');
                        carry=0;
                    }
                    else{
                        sb.insert(0,'0');
                        carry=0;
                    }
                    j--;
                }
            }
        }
        if(carry==1){
            sb.insert(0,'1');
        }
        return sb.toString();
    }
}