class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        int n = heights.length;
        Integer[] ind = new Integer [n];
        for (int i = 0; i < n; i++){
            ind[i] = i;
        }
        Arrays.sort(ind, (a,b) -> Integer.compare(heights[b], heights[a]));
        String[] res = new String[n];
        for (int i = 0; i < n; i++){
            res[i] = names[ind[i]];
        }
        return res;
    }
}
