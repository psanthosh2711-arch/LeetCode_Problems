class Solution {
    public static void dfs(int[][] isConnected,int[] visited,int row,Queue<Integer> queue){
        visited[row]=1;
        queue.add(row);
        while(!queue.isEmpty()){
            int val=queue.poll();
            for(int i=0;i<isConnected.length;i++){
                if(isConnected[val][i]==1){
                    if(visited[i]==0){
                        visited[i]=1;
                        queue.add(i);
                    }
                }
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
        int[] visited=new int[n];
        int count=0;
        Queue<Integer> queue=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            if(visited[i]==0){
                count=count+1;
                dfs(isConnected,visited,i,queue);
            }
        }
        return count;
    }
}