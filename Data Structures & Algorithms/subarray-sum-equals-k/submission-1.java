class Solution {
    public int subarraySum(int[] nums, int k) {
        int sub1 = 0, answer = 0;
        Map<Integer, Integer> sub = new HashMap<>();
        // pre-enter the condition of a perfect match
        sub.put(0, 1);

        for (int num : nums) {
            // prefix sum of the first subarray
            sub1 += num;
            // prefix sum of the second subarray
            int sub2 = sub1 - k;
            
            // does this second subarray exist ?
            // have we gone through this previously ?
            answer += sub.getOrDefault(sub2, 0);
            // add the first subarray we found to the hashmap
            sub.put(sub1, sub.getOrDefault(sub1, 0) + 1);
        }

        return answer;
    }
}

// [2, -1, 1, 2], k = 2

// [2],             s = 2, d = 0
// [2, -1],         s = 1, d = -1 
// [2, -1, 1],      s = 2, d = 0
// [2, -1, 1, 2],   s = 4, d = 2

// answer = 4
// { 0 : 1, 2 : 2, 1 : 1,  }