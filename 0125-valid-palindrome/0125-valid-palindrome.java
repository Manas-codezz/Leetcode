class Solution {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase();
        StringBuilder sb=new StringBuilder();
        for (int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if (ch>=97 && ch<=122 || ch>=48 && ch<=57 ){
                sb.append(ch);
            }
        }    
        int n=sb.length();
        int i=0;
        int j=n-1;
        while(i<j){
            if(sb.charAt(i) != sb.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
        }
}