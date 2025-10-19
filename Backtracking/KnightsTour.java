class KnightsTour {

    static boolean found = false;

    public static boolean isMovePossible(int i, int j, int[][] isVisited) {
        if (i >= 0 && i < isVisited.length && j >= 0 && j < isVisited.length && isVisited[i][j] == 0) {
            return true;
        }
        return false;
    }

    public static void solve(int[][] isVisited, int[][] ans, int i, int j, int n) {

        if (found) return;

        ans[i][j] = n;

        if (n == ans.length * ans.length - 1) {
            ans[i][j] = n;
            found = true;
            return;
        }

        // We will move in the way:

        // Bottom Right
        if (isMovePossible(i + 2, j + 1, isVisited)) { // down
            isVisited[i + 2][j + 1] = 1;
            ans[i + 2][j + 1] = n;
            solve(isVisited, ans, i + 2, j + 1, n + 1);
            if (found)
                return;
            isVisited[i + 2][j + 1] = 0;
        }
        if (isMovePossible(i + 1, j + 2, isVisited)) { // up
            isVisited[i + 1][j + 2] = 1;
            ans[i + 1][j + 2] = n;
            solve(isVisited, ans, i + 1, j + 2, n + 1);
            if (found)
                return;
            isVisited[i + 1][j + 2] = 0;
        }


        // Bottom Left
        if (isMovePossible(i + 1, j - 2, isVisited)) { // up
            isVisited[i + 1][j - 2] = 1;
            ans[i + 1][j - 2] = n;
            solve(isVisited, ans, i + 1, j - 2, n + 1);
            if (found)
                return;
            isVisited[i + 1][j - 2] = 0;
        }
        if (isMovePossible(i + 2, j - 1, isVisited)) { // down
            isVisited[i + 2][j - 1] = 1;
            ans[i + 2][j - 1] = n;
            solve(isVisited, ans, i + 2, j - 1, n + 1);
            if (found)
                return;
            isVisited[i + 2][j - 1] = 0;
        }



        // Top Left
        if (isMovePossible(i - 2, j - 1, isVisited)) { // up
            isVisited[i - 2][j - 1] = 1;
            ans[i - 2][j - 1] = n;
            solve(isVisited, ans, i - 2, j - 1, n + 1);
            if (found)
                return;
            isVisited[i - 2][j - 1] = 0;
        }
        if (isMovePossible(i - 1, j - 2, isVisited)) { // down
            isVisited[i - 1][j - 2] = 1;
            ans[i - 1][j - 2] = n;
            solve(isVisited, ans, i - 1, j - 2, n + 1);
            if (found)
                return;
            isVisited[i - 1][j - 2] = 0;
        }


        // Top Right
        if (isMovePossible(i - 1, j + 2, isVisited)) { // down
            isVisited[i - 1][j + 2] = 1;
            ans[i - 1][j + 2] = n;
            solve(isVisited, ans, i - 1, j + 2, n + 1);
            if (found)
                return;
            isVisited[i - 1][j + 2] = 0;
        }
        if (isMovePossible(i - 2, j + 1, isVisited)) { // up
            isVisited[i - 2][j + 1] = 1;
            ans[i - 2][j + 1] = n;
            solve(isVisited, ans, i - 2, j + 1, n + 1);
            if (found)
                return;
            isVisited[i - 2][j + 1] = 0;
        }

        
        

        ans[i][j] = -1;

    }

    public static int[][] solveKnightsTour(int size) {
        int[][] ans = new int[size][size];
        int[][] isVisited = new int[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                isVisited[i][j] = 0;
                ans[i][j] = -1;
            }
        }
        isVisited[0][0] = 1; // for 1st cell
        ans[0][0] = 0; // for 1st cell
        found = false; // reset
        solve(isVisited, ans, 0, 0, 0);
        return ans;
    }

    public static void main(String[] args) {
        int[][] arr = solveKnightsTour(5);
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}