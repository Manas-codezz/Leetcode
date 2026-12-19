class Solution {
    public String clearDigits(String s) {
       StringBuilder sb=new StringBuilder();
        int n=s.length();
        for (int i=0;i<n;i++){
            char ch=s.charAt(i);

            if(ch>=48 && ch<=57){
                sb.deleteCharAt(sb.length()-1);

            }else{
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}