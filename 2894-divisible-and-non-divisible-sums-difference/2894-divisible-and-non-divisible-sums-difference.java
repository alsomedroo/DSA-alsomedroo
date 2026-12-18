class Solution {
    public int differenceOfSums(int n, int m) {
        int x = 0;
        int j = 1;
        for(int i = 1; i<=n ; i++){
            if(m*j==i){
                x-=i;
                j++;
            }
            else x+=i;

        }
        return x;
    }
}