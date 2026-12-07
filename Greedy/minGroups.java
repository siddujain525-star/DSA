class Solution {
    public int minGroups(int[][] intervals) {
        int n = intervals.length();
        int start = new start(n);
        int end = new end(n);
        for(int i = 0 ; i <n ; i++){
            start[i] = interval[i][0];
            end[i] = interval[i][1];
        }
        Arrays.sort(start);
        Arrays.sort(end);

        int grp = 0 ;
        int endprt = 0;

        for(int start:start){ if(start>end[endprt])
        endptr++;

        }
           else{
            grp++;
           }
    }
        return group++;
    }
}
