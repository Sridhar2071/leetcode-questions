class Solution {
    public boolean isPowerOfFour(int n) {
        int count=0;
        int temp=n;
        while(n!=0){
            n=n/4;
            count++;
        }
        double pov=Math.pow(4,count-1);
        if(temp==pov){
            return true;
        }else{
            return false;
        }
         }
}