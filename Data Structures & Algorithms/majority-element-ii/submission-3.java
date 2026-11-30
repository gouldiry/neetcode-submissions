class Solution {
    public List<Integer> majorityElement(int[] nums) {
      Map<Integer, Integer> newMap = new HashMap<>();
      List<Integer> res = new ArrayList<>();
      for(int num : nums){
        newMap.put(num, newMap.getOrDefault(num, 0) + 1);
      }
      for(int num : nums){
          if(newMap.get(num) > nums.length / 3 && !res.contains(num)){
            res.add(num);
          }
        }
        return res;
    }
}