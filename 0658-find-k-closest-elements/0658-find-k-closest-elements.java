class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int n:arr){
            map.put(n,Math.abs(n-x));
        }

        List<Integer> list=new ArrayList<>();
        for(int num:arr){
            list.add(num);
        }

        list.sort((a,b)->{
                if(!map.get(a).equals(map.get(b))){
                    return map.get(a)-map.get(b);
                }
                return a-b;
        });
        list=list.subList(0,k);
         Collections.sort(list);
         return list;
    }
}