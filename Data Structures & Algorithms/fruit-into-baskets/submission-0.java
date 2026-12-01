class Solution {
    public int totalFruit(int[] fruits) {
        int left = 0;
        int res = 0;
        Map<Integer, Integer> newMap = new HashMap<>();
        
        for (int right = 0; right < fruits.length; right++) {
            newMap.put(fruits[right], newMap.getOrDefault(fruits[right], 0) + 1);
            
            while (newMap.size() > 2) {
                newMap.put(fruits[left], newMap.get(fruits[left]) - 1);
                if (newMap.get(fruits[left]) == 0) {
                    newMap.remove(fruits[left]);
                }
                left++;
            }
            
            res = Math.max(res, right - left + 1);
        }
        
        return res;
    }
}
