class Solution {
    public double largestTriangleArea(int[][] points) {
      int x1,x2,x3,y1,y2,y3,n;
      double s=0.0,max=0.0;
      n=points.length;
      for (int i = 0; i < n - 2; i++) {
    for (int j = i + 1; j < n - 1; j++) {
        for (int k = j + 1; k < n; k++) {
         x1=points[i][0];
         x2=points[j][0];
         x3=points[k][0];
         y1=points[i][1];
         y2=points[j][1];
         y3=points[k][1];
    s=0.5*Math.abs((x1*(y2-y3)+x2*(y3-y1)+x3*(y1-y2)));   
    if(s>max)
    max=s;
        }
    }
      }
    return max;
}
}