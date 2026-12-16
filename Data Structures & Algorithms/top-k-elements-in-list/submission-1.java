class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        /*
            1. nlogn + n
            2. O(n + nlogn + k)
            3. O(n + nlogk)
        */

        Map<Integer, Integer> mp = new HashMap<>();

        for(int num: nums) {
            mp.put(num, mp.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        for(int key: mp.keySet()) {
            pq.add(new int[]{key, mp.get(key)});

            if(pq.size() > k) pq.poll();
        }

        List<Integer> ans = new ArrayList<>();
        while(pq.isEmpty() != true) {
            ans.add(pq.poll()[0]);
        }

        return ans.stream().mapToInt(Integer::intValue).toArray();
    }
}
