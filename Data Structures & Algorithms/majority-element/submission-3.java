public class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer, Integer> newMap = new HashMap<>();
        int res = 0;
        int maxCount= 0;
        for(int num : nums){
            newMap.put(num, newMap.getOrDefault(num, 0) + 1);
            if(newMap.get(num) > maxCount){
                maxCount = newMap.get(num);
                res = num;
            }
        }
        return res;
    }
}