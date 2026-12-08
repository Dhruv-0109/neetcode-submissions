class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        
        if(intervals.length < 1) return 0;

        int toRemove = 0;
        Arrays.sort(intervals,(a,b) -> Integer.compare(a[0],b[0]));

        System.out.println("After Sorting:" + Arrays.deepToString(intervals));

        int prevEnd = intervals[0][1];

        for(int current=1; current <intervals.length; current ++)
        {
           int start = intervals[current][0];  int end = intervals[current][1];

           if(prevEnd > start)
           {
               toRemove++;
               prevEnd = Math.min(prevEnd, end);
           }
           else prevEnd = end;
        }

        return toRemove;

    }
}