class Solution {
    public String reverseWords(String s) {
        String str[]=s.trim().split(" +");
        StringBuilder sbr=new StringBuilder();
       for(int i=str.length-1;i>=0;i--){
                sbr.append(str[i]);
                if(i!=0){
                    sbr.append(" ");
                }
       }
        return sbr.toString();
    }
}