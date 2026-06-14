class Solution {
    public boolean hasDuplicate(int[] nums) {
        if (nums.length <= 1) return false;
        // for(int i =0; i<=nums.length();i++)
        int m=nums.length/2;
        int[] l = Arrays.copyOfRange(nums, 0, m);
        int[] r = Arrays.copyOfRange(nums, m, nums.length);
        if (hasDuplicate(l) || hasDuplicate(r)) return true;
        Arrays.sort(l);
        Arrays.sort(r);
        int i = 0, j = 0;
        while (i < l.length && j < r.length) {
            if (l[i] == r[j]) return true;
            else if (l[i] < r[j]) i++;
            else j++;
        }

        return false;
    }
}