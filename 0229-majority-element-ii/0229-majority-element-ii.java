class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();

        Arrays.sort(nums);

        int k = nums.length / 3;
        int ele = nums[0];
        int cnt = 1;

        for (int i = 1; i < nums.length; i++) {

            if (ele == nums[i]) {
                cnt++;
            } else {
                if (cnt > k) {
                    list.add(ele);
                }

                ele = nums[i];
                cnt = 1;
            }
        }

        // Check the last element's frequency
        if (cnt > k) {
            list.add(ele);
        }

        return list;
    }
}