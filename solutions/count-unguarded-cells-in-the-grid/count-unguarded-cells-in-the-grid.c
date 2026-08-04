int countUnguarded(int m, int n, int** guards, int guardsSize,
                   int* guardsColSize, int** walls, int wallsSize,
                   int* wallsColSize) {

    int grid[m][n];


    for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {
            grid[i][j] = 0;
        }
    }

   
    for (int i = 0; i < guardsSize; i++) {
        int r = guards[i][0];
        int c = guards[i][1];
        grid[r][c] = 1;
    }

    
    for (int i = 0; i < wallsSize; i++) {
        int r = walls[i][0];
        int c = walls[i][1];
        grid[r][c] = 2;
    }

    
    int dr[] = {-1, 1, 0, 0};
    int dc[] = {0, 0, -1, 1};


    for (int i = 0; i < guardsSize; i++) {

        int r = guards[i][0];
        int c = guards[i][1];

        for (int d = 0; d < 4; d++) {

            int nr = r + dr[d];
            int nc = c + dc[d];

            while (nr >= 0 && nr < m && nc >= 0 && nc < n) {

                
                if (grid[nr][nc] == 1 || grid[nr][nc] == 2)
                    break;

               
                grid[nr][nc] = 3;

                nr += dr[d];
                nc += dc[d];
            }
        }
    }

    // Count unguarded empty cells
    int count = 0;

    for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {
            if (grid[i][j] == 0)
                count++;
        }
    }

    return count;
}