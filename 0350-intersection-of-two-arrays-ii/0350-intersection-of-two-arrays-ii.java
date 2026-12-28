class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        HashMap <Integer,Integer> map = new HashMap<>();
        int [] ans = new int[Math.min(nums1.length,nums2.length)];
        int k = 0;
        if(nums1.length>nums2.length){
            for(int i = 0;i<nums2.length;i++){
                map.put(nums2[i],map.getOrDefault(nums2[i], 0) + 1);
            }
            for(int j = 0;j<nums1.length;j++){
                if(map.getOrDefault(nums1[j],0)>0){
                    ans[k] = nums1[j];
                    k++;
                    map.put(nums1[j], map.get(nums1[j]) - 1);
                }
            }
        }
        else{
            for(int i = 0;i<nums1.length;i++){
                map.put(nums1[i],map.getOrDefault(nums1[i], 0) + 1);
            }
            for(int j = 0;j<nums2.length;j++){
                if(map.getOrDefault(nums2[j],0)>0){
                    ans[k] = nums2[j];
                    k++;
                    map.put(nums2[j], map.get(nums2[j]) - 1);
                }
            }
        }
        return Arrays.copyOf(ans, k);
    }
}