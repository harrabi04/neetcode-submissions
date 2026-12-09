class Solution {
    public int[][] kClosest(int[][] points, int k) {
        List<List<Integer>> result = new ArrayList<>();
        PriorityQueue<Point> minHeap = new PriorityQueue<>(
            Comparator.comparingDouble(Point::getDistanceFromCenter)
        );

        for(int[] p : points){
            Point point = new Point();
            point.x = p[0];
            point.y = p[1];
            minHeap.add(point);
        }
    
        int i = 0;
        while(i < k){
            Point p = minHeap.poll();
            result.add(List.of(p.x,p.y));
            i++;
        }

        return result.stream()
            .map(innerList -> innerList.stream().mapToInt(Integer::intValue).toArray())
            .toArray(int[][]::new);

    }



    public class Point {
        int x;
        int y;
        public double getDistanceFromCenter(){
            return Math.sqrt(x * x + y * y);
        }

        public String toString(){
            return "{" + x + "," + y +"}" + ":" + getDistanceFromCenter() ;
        }
    }
}
