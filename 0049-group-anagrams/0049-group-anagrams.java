class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
    HashMap<String,List<String>> map=new HashMap<>();
            for(int i=0;i<strs.length;i++){
                char ch[]=strs[i].toCharArray();
                Arrays.sort(ch);
                String st=String.valueOf(ch);

                if(!map.containsKey(st)){
                List<String> list=new ArrayList<>();

                    list.add(strs[i]);
                    map.put(st,list);
                }
                else{
                map.get(st).add(strs[i]);
                }
            
        }
         ArrayList<List<String>> list=new ArrayList<>(map.values());
         return list;
    }
}