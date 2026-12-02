class Solution {
    public int maximalRectangle(char[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[] heights = new int[n];
        int maxArea = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == '1') {
                    heights[j]++;
                } else {
                    heights[j] = 0;
                }
            }

            int[] stack = new int[n + 1];
            int top = -1;

            for (int j = 0; j <= n; j++) {
                int height = j == n ? 0 : heights[j];

                while (top >= 0 && heights[stack[top]] > height) {
                    int h = heights[stack[top--]];
                    int width = top == -1 ? j : j - stack[top] - 1;
                    maxArea = Math.max(maxArea, h * width);
                }

                stack[++top] = j;
            }
        }

        return maxArea;
    }
}