// Last updated: 12/14/2026, 12:04:40 PM
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3        HashSet<Integer> set=new HashSet<>();
4        for(int i:nums){
5            if(!set.add(i)){
6                return true;
7            }
8        }
9        return false;
10    }
11}