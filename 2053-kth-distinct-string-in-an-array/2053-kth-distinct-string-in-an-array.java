class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map=new HashMap<>();
        HashMap<String,Integer> index=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }
            else{
                map.put(arr[i],1);
                index.put(arr[i],i);
            }
        }
        PriorityQueue<String> pq=new PriorityQueue<>((a,b)->{
            return index.get(a)-index.get(b);
        });
        for(int i=0;i<arr.length;i++){
            if(map.get(arr[i])==1 && k>0){
                pq.add(arr[i]);
                k--;
            }
            if(k==0){
                return arr[i];
            }
        }
        return "";
    }
}