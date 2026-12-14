// Last updated: 12/14/2026, 8:32:20 PM
1class Solution {
2    public boolean isAnagram(String s, String t) {
3        int[] check=new int[26];
4        for(char c:s.toCharArray()){
5            check[c-'a']++;
6        }
7        for(char c:t.toCharArray()){
8            check[c-'a']--;
9        }
10        for(int i:check){
11            if(i!=0) return false;
12        }
13        return true;
14    }
15}