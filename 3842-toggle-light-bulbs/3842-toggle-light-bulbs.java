class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<bulbs.size();i++){
            int val=bulbs.get(i);
            if(map.containsKey(val)){
                map.put(val,map.get(val)*(-1));
            }
            else{
                map.put(val,1);
            }
            
        }
        List<Integer> list=new ArrayList<>();
        for(int key:map.keySet()){
            if(map.get(key)==1){
                list.add(key);
            }
        }
        Collections.sort(list);
        return list;
    }
}