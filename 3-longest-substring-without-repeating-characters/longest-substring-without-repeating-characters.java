class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int max= 0;
        for(int i =0;i<n;i++){
         boolean[] visited =  new boolean[128];
         for(int j = i;j<n;j++){
             char ch = s.charAt(j);
             if(visited[ch]){break ;}
             visited[ch]=true;
             int length = j-i+1;
             max=Math.max(max,length);
         }
        }
        return max;      
    }
}