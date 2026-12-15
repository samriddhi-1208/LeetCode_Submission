class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> ans= new ArrayList<>();
String[] key={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
 if (digits.length() == 0)
            return ans;
String s="";
f(0,s,ans,digits,key);
return ans;
}
    public void f(int ind,String s,List<String> ans,String digits,String[] key){
        if(s.length()==digits.length()){
            ans.add(s);
            return;
        }
        String curr=key[digits.charAt(ind)-'0'];
        for(int i = 0;i<curr.length();i++){
            // s+=curr.charAt(i);
            f(ind+1,s+curr.charAt(i),ans,digits,key);
                // s = s.substring(0, s.length() - 1);
        }
    } 
}