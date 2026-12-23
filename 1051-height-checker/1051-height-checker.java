class Solution {
    public int heightChecker(int[] heights) {
        int[] newHeights = new int[heights.length];
        System.arraycopy(heights, 0, newHeights, 0, heights.length);
        Arrays.sort(newHeights);
        int count = 0;
        for (int i = 0; i < heights.length; i++) {
            if (heights[i] != newHeights[i]) {
                count++;
            }
        }
        return count;
    }
}