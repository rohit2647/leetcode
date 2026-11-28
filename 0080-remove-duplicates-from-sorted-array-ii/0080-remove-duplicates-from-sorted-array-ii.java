class Solution {
    public int removeDuplicates(int[] nums) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        ArrayList<Integer> arr = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            if (hm.getOrDefault(nums[i], 0) < 2) {
                arr.add(nums[i]);
                hm.put(nums[i], hm.getOrDefault(nums[i], 0) + 1);
            }
        }

        for (int i = 0; i < arr.size(); i++) {
            nums[i] = arr.get(i);
        }

        return arr.size();
    }
}