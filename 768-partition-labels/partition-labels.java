class Solution {
    public List<Integer> partitionLabels(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        HashMap<Character,Integer> temp=new HashMap<>();
        ArrayList<Integer> list=new ArrayList<>();
        int i=0;
        int j=0;
        while(i!=s.length()){
            temp.put(s.charAt(i),temp.getOrDefault(s.charAt(i),0)+1);
            boolean check=true;
            for(char ch : temp.keySet()){
                if(!temp.get(ch).equals(map.get(ch))){
                  check=false;
                  break;
                }
            }
            if(check==true){
                list.add(i-j+1);
                j=i+1;
                temp.clear();
            }
            i++;
        }
        return list;
    }
}