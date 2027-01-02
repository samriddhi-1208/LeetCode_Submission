class Solution {
    public int numIslands(char[][] grid) {
    int c = 0;
    int m = grid.length;
    int n = grid[0].length;
    for(int i=0;i<m;i++){
        for(int j=0;j<n;j++){
            if(grid[i][j]=='1'){
                c++;
                dfs(grid,i,j);
            }
        }
    }    
    return c;
    }
    void dfs(char[][] grid,int i,int j){
        int m = grid.length;
        int n = grid[0].length;
        if(i<0 || j<0 || i>=m || j>=n ||grid[i][j]=='0'){
            return;
        }
        grid[i][j]='0';
        dfs(grid,i+1,j);
        dfs(grid,i-1,j);
        dfs(grid,i,j+1);
        dfs(grid,i,j-1);
    }
}



// import java.util.*;

// class Solution {
//     public int numIslands(char[][] grid) {
        //  int m = grid.length;
// int n = grid[0].length;
// int c=0;
// boolean[][] vis = new boolean[m][n];
// for(int i=0;i<m;i++){
//     for(int j=0;j<n;j++){
//         if(grid[i][j]=='1' &&!vis[i][j]){
//             c++;
//             bfs(grid,i,j,vis);
//         }
//     }
// }
// return c;
// }
// void bfs(char[][] grid,int i,int j, boolean[][] vis){
//       int m = grid.length;
//         int n = grid[0].length;

//         Queue<int[]> q = new LinkedList<>();
//         q.offer(new int[]{i, j});
//         visited[i][j] = true;

//         int[][] dirs = {
//             {1, 0}, {-1, 0}, {0, 1}, {0, -1}
//         };

//         while (!q.isEmpty()) {
//             int[] cell = q.poll();
//             int r = cell[0];
//             int c = cell[1];

//             for (int[] d : dirs) {
//                 int nr = r + d[0];
//                 int nc = c + d[1];

//                 if (nr >= 0 && nc >= 0 &&
//                     nr < m && nc < n &&
//                     grid[nr][nc] == '1' &&
//                     !visited[nr][nc]) {
//  visited[nr][nc] = true;
//                     q.offer(new int[]{nr, nc});
//                 }
//             }
//         }
//     }
// }
//         return count;
//     }
// }