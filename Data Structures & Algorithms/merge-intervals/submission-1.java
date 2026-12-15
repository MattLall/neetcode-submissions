class Solution {
    public int[][] merge(int[][] intervals) {
        List<int[]> list = new ArrayList<>();
        int[] cur = null;
        for (int[] i : intervals) {
            if (cur == null) {
                cur = i;
                continue;
            }
            if (i[1] < cur[0]) {
                list.add(i);
            } else if (cur[1] < i[0]) {
                list.add(cur);
                cur = i;
            } else {
                cur[0] = Math.min(cur[0], i[0]);
                cur[1] = Math.max(cur[1], i[1]);
            }
        }
        if (cur != null) {
            list.add(cur);
        }
        return list.toArray(new int[list.size()][2]);
    }
}
