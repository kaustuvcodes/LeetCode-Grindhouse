class DSU {
    int[] p;
    int[] r;

    DSU(int n){
        p = new int[n + 1];
        r = new int[n + 1];
        for(int i = 0; i < n; i++){
            p[i] = i;
            r[i] = 0;
        }
    }
    public int find(int i){
        if(i == p[i]){
            return i;
        }
        return p[i] = find(p[i]);
    }
    public boolean union(int x , int y){
        int xr = find(x);
        int yr = find(y);

        if(xr != yr){
            if(r[xr] < r[yr]){
                p[xr] = yr;
            }
            else if(r[xr] > r[yr]){
                p[yr] = xr;
            }
            else{
                p[xr] = yr;
                r[yr]++;
            }
            return true;
        }
        return false;
    }
}
class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        char[] arr = s.toCharArray();
        int n = arr.length;
        DSU dsu = new DSU(n);
        for (List<Integer> p : pairs) {
            dsu.union(p.get(0), p.get(1));
        }
        HashMap<Integer, List<Integer>> mp = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = dsu.find(i);
            mp.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
        }
        for (List<Integer> indices : mp.values()) {
            List<Character> chars = new ArrayList<>(indices.size());
            for (int idx : indices) {
                chars.add(arr[idx]);
            }
            Collections.sort(chars);
            for (int k = 0; k < indices.size(); k++) {
                arr[indices.get(k)] = chars.get(k);
            }
        }
        return new String(arr);
    }
}