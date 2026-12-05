class Solution {
    public int[] countBits(int n) {
      int[] ans= new int[n+1];
    //   for(int i = 0;i<=n;i++){
    //     int c=0;
    //     int a = i;
    //     while(a>0){
    //         a=a&(a-1);
    //         c++;
    //     }
    //     ans[i]=c;
    //   }  
    //   return ans;

    ans[0]=0;
    for(int i = 1;i<=n;i++){
        if(i%2==0){
            ans[i]=ans[i/2];
        }
        else{
            ans[i]=ans[i/2]+1;
        }
    }
    return ans;
    }
}