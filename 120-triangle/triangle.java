class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int dp[] = new int[n];

        for(int j=0;j<n;j++){
            dp[j] = triangle.get(n-1).get(j);
        }

        for(int i=n-2;i>=0;i--){
            int arr[] = new int[i+1];

            for(int j=i;j>=0;j--){
                arr[j] = triangle.get(i).get(j) + Math.min(dp[j], dp[j+1]);
            }

            dp = arr;
        }

        return dp[0];
    }
}