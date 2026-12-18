class Solution {
    public int findKthLargest(int[] nums, int k) {

        // Min Heap bannan hai phele
        // Smallest element hamesha top par rahega
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        // Array ke saare elements check krne hai
        for (int num : nums) {

            // Current element Heap mein add hoga
            pq.add(num);

            // Agar Heap mein k se zyada elements hain
            if (pq.size() > k) {

                // Sabse chhota element remove karenge 
                pq.poll();
            }
        }

        // Heap mein k largest elements hain
        // Unmein sabse chhota kth largest hoga...peek se show hoga
        return pq.peek();
    }
}