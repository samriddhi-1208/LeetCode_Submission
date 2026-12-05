class Solution {
    public int hammingWeight(int n) {
    //  int c=0;
    //  for(int i =0;i<=31;i++){
    //     if((n&(1<<i))!=0){
    //         c++;
    //     }
    //  }   
    //  return c;

    int c=0;
    while(n!=0){
    n=n & (n-1);
    c++;
    }
    return c;
    }
}