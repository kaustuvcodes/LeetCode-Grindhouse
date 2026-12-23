class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans = new ArrayList<>();
        int[] arr = new int[n+1];
        for (int i = 1; i <= n; i++) {
            arr[i] = i;
        }

        combinations(1, arr, ans, new ArrayList<>(), k);

        return ans;
    }

    void combinations(int index, int[] arr, List<List<Integer>> ans, List<Integer> list, int k) {
        // if (index == arr.length)  
        if (list.size() == k) {
            ans.add(new ArrayList<>(list));
            return;
        }
        if (index == arr.length) return;
        
        list.add(arr[index]);
        combinations(index+1, arr, ans, list, k);
        list.remove(list.size() - 1);

        combinations(index+1, arr, ans, list, k);
    }
}