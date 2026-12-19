class Solution {
    public String kthLargestNumber(String[] nums, int k) {

        // Array ko numbers ke ascending order mein sort krna hai
        Arrays.sort(nums, (a, b) -> {

            // Jiski length zyada hai, wo number bada hai
            if (a.length() != b.length()) {
                return a.length() - b.length();
            }

            // Agar length same hai toh digit by digit compare krenge 
            return a.compareTo(b);
        });

        // Ascending array mein kth largest element
        // end se kth position par milega
        return nums[nums.length - k];
    }
}