class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        // HashMap<Integer,Integer> map=new HashMap<>();
        // for(int i=0;i<bulbs.size();i++){
        //     int val=bulbs.get(i);
        //     if(map.containsKey(val)){
        //         map.put(val,map.get(val)*(-1));
        //     }
        //     else{
        //         map.put(val,1);
        //     }
            
        // }
        // List<Integer> list=new ArrayList<>();
        // for(int key:map.keySet()){
        //     if(map.get(key)==1){
        //         list.add(key);
        //     }
        // }
        // Collections.sort(list);
        // return list;


        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<bulbs.size();i++){
            if(set.contains(bulbs.get(i))){
                set.remove(bulbs.get(i));
            }
            else{
                set.add(bulbs.get(i));
            }
        }
        List<Integer> list=new ArrayList<>(set);
        Collections.sort(list);
        return list;
    }
}