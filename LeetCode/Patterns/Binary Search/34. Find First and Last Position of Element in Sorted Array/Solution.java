
class Solution {

    static int lower(int[] a, int target) {
        int l = 0;
        int h = a.length - 1;

        while (l <= h) {
            int mid = l + (h - l) / 2;

            if (a[mid] >= target) {
                h = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return l;
    }

    static int upper(int[] a, int target) {
        int l = 0;
        int h = a.length - 1;

        while (l <= h) {
            int mid = l + (h - l) / 2;

            if (a[mid] > target) {
                h = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return l;
    }
    public int[] searchRange(int[] a, int target) {
        int first = lower(a, target);
        int last = upper(a, target) - 1;
        if (first == a.length || a[first] != target) {
            return new int[]{-1, -1};
        }
        return new int[]{first, last};
    }
}
