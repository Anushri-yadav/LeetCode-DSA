class Solution {
    public boolean isPalindrome(int x) {
        int m=x;
        int rev=0;
        if(x<0) return false;
        while(m>0){
            rev=10*rev +m%10;
            m=m/10;
        }
        if(rev==x) return true;
        return false;
    }
}