// 3964. Minimum Lights to Illuminate a Road

/* You are given an integer array lights of length n, representing positions 0 through n - 1 on a road.
For each position i:
  If lights[i] = v, where v > 0, there is a working bulb at position i that illuminates every position from max(0, i - v) to min(n - 1, i + v), inclusive.
  If lights[i] = 0, there is no working bulb at position i.
A position is visible if it is illuminated by at least one working bulb.
You may install additional bulbs at any positions. Each additional bulb installed at position j illuminates positions from max(0, j - 1) to min(n - 1, j + 1), inclusive.
Return the minimum number of additional bulbs required to make every position on the road visible. */

class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] arr = new int[n];
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v != 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);
                diff[l]++;
                diff[r + 1]--;
            }
        }
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += diff[i];
            arr[i] = sum > 0 ? 1 : 0;
        }
        int res = 0;
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0)
                count++;
            if (arr[i] == 1 || i == arr.length - 1) {
                if (count > 0) {
                    res += (count + 2) / 3;
                    count = 0;
                }
            }
        }
        return res;
    }
}
