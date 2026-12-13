class Solution {

    static String shift(int ch,int idx){

        char ch1=(char)(ch+idx);
        return ch1+"";
    }

    public String replaceDigits(String s) {
    StringBuilder sbr=new StringBuilder();
    for(int i=0;i<s.length();i++){

        if(i%2==0){
            sbr.append(s.charAt(i));
        }
        else{
            sbr.append(shift(s.charAt(i-1),Integer.parseInt(s.charAt(i)+"")));
        }
    }
        return String.valueOf(sbr);
    }
}