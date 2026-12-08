class Solution {
    public int findMinArrowShots(int[][] points) {

        if(points.length < 1) return 0;
        if(points.length == 1) return 1;

        Arrays.sort(points,(a,b) -> Integer.compare(a[0],b[0]));

        int minEnd = points[0][1];
        int arrows = 1;

        for(int i=1; i<points.length; i++)
        {
            int start = points[i][0]; int end = points[i][1];

            if(start > minEnd) 
            {
                arrows++;
                minEnd = end;
            }

            else
                minEnd = Math.min(end, minEnd);
        }
        return arrows;
    }
}
