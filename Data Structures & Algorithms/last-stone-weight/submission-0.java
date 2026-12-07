class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for(Integer n : stones){
            maxHeap.add(n);
        }

        while(maxHeap.size() >= 2){
            int x = maxHeap.poll();
            int y = maxHeap.poll();
            if(x - y > 0){
                maxHeap.add(x - y);
            }
        }

        if(maxHeap.size() == 1) return maxHeap.peek();

        return 0;
    }
}
