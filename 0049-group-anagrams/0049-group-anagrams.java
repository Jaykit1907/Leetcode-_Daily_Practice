import java.util.Arrays;
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map=new HashMap<>();
        for(int i=0;i<strs.length;i++){
            char word[]=strs[i].toCharArray();
            Arrays.sort(word);
            String st=String.valueOf(word);
            if(!map.containsKey(st)){
                List<String> list=new ArrayList<>();
                list.add(strs[i]);
                map.put(st,list);
            }
            else{
                map.get(st).add(strs[i]);
            }

        }
        List<List<String>> result=new ArrayList<>(map.values());

        return result;
    }
}