class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        HashSet<List<Integer>> set = new HashSet<>();
        for (int first = 0; first < nums.length; first++) {
            for (int second = first + 1; second < nums.length; second++) {
                int sum = nums[first] + nums[second];
                int required = -sum;
                int used = 0;
                if (nums[first] == required) {
                    used++;
                }
                if (nums[second] == required) {
                    used++;
                }
                if (map.getOrDefault(required, 0) >= used + 1) {
                    List<Integer> list1 = new ArrayList<>();
                    list1.add(nums[first]);
                    list1.add(nums[second]);
                    list1.add(required);
                    Collections.sort(list1);
                    if (set.add(list1)) {
                        list.add(list1);
                    }
                }
            }
        }
        return list;
    }
}
