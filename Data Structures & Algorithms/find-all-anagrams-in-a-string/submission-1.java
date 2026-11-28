class Solution{
    public List<Integer> findAnagrams(String s,String p){
        List<Integer>ans=new ArrayList<>();
        if(p.length()>s.length()){
            return ans;
        }
        int[] pCount=new int[26];
        int[] sCount=new int[26];
        for(int i=0;i<p.length();i++)
        {
            pCount[p.charAt(i)-'a']++;
        }
        int k=p.length();
        for(int i=0;i<s.length();i++)
        {
            sCount[s.charAt(i)-'a']++;
            if(i>=k){
                sCount[s.charAt(i-k)-'a']--;
            }
            if(Arrays.equals(pCount,sCount)){
                ans.add(i-k+1);
            }
        }
        return ans;
    }
}