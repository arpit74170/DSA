import java.util.*;
class reverse{
    public static int largestRectangleArea(int[] heights) {
          Stack<Integer> s = new Stack<>();
          int ca=0;
          int ans=0;
          int n=heights.length;
          int r[]=new int[heights.length];
          int l[]=new int[heights.length];
          // right 
          for(int i=n-1;i>=0;i--){
            while(s.size()>0 && heights[s.peek()]>=heights[i]){
                s.pop();
            }
            r[i]=s.empty()?n:s.peek();
            s.push(i);
          }
         s.clear();
          // left 
          for(int i=0;i<n;i++){
            while(s.size()>0 && heights[s.peek()]>=heights[i]){
                s.pop();
            }
            l[i]=s.empty()?-1:s.peek();
            s.push(i);
          }
          for(int i=0;i<n;i++){
          ca=heights[i]*(r[i]-l[i]-1);
          ans=Math.max(ans,ca);
          }
          return ans;
    }
    public static void main(String args[])
    {
        int[] heights = {2,1,5,6,2,3};
        int result = largestRectangleArea(heights);
        System.out.print(result);
    }
}