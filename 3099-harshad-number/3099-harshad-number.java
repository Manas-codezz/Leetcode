class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int sum=0;
        int ori=x;
        while(x>0){
            sum=sum+x%10;
            x=x/10;
        }
        if (ori%sum!=0){
            return -1;
        }
        return sum;
    }
}