class Solution {
    public int smallestEvenMultiple(int n) {
        int i = 2;
        int x = n;
        while(true){
            if(x%2==0)return x;
            x = n*i;
            i++;
        }
        
    }
}