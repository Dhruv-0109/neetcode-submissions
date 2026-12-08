/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {

        if(intervals.size() < 1) return 0;

        intervals.sort((a,b)-> Integer.compare(a.start,b.start));

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(Interval interval : intervals)
        {
            if(pq.isEmpty()) pq.add(interval.end);

            else{
                if(interval.start >= pq.peek())
                {
                    pq.poll();
                    pq.add(interval.end);
                }
                else{
                    pq.add(interval.end);
                }
            }
        }
        return pq.size();
        
    }
}
