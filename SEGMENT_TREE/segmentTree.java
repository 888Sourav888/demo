public class segmentTree {

    public int[] seg;
    public int n;

    public segmentTree(int n) {
        seg = new int[4 * n];
        this.n = n;
    }

    public void build(int[] arr, int low, int high, int ind) {
        // Base Case
        if (low == high) {
            seg[ind] = arr[low];
            return;
        }

        // Recursive Case
        int mid = low + (high - low) / 2;

        build(arr, low, mid, 2 * ind + 1);
        build(arr, mid + 1, high, 2 * ind + 2);

        seg[ind] = Math.min(seg[2 * ind + 1], seg[2 * ind + 2]);
    }

    public int query(int ind, int l, int r, int low, int high) {
        // No overlap
        if (r < low || l > high)
            return Integer.MAX_VALUE;

        if (low >= l && high <= r)
            return seg[ind];

        int mid = low + (high - low) / 2;

        int left = query(2 * ind + 1, l, r, low, mid);
        int right = query(2 * ind + 2, l, r, mid + 1, high);

        return Math.min(left, right);
    }

    public void update(int ind, int low, int high, int i, int val) {
        // base case
        if (low == high) {
            seg[ind] = val;
            return;
        }

        int mid = low + (high - low) / 2;

        if (i <= mid)
            update(2 * ind + 1, low, mid, i, val);
        else
            update(2 * ind + 2, mid + 1, high, i, val);

        seg[ind] = Math.min(seg[2 * ind + 1], seg[2 * ind + 2]);
    }
}
