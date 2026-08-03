
public class segmentTreeDemo {
    public static void main(String[] args) {
        int[] arr = { 1, 3, 5, 7, 9, 11 };

        segmentTree tree = new segmentTree(arr.length);
        tree.build(arr, 0, arr.length - 1, 0);

        System.out.println("Segment Tree: " + java.util.Arrays.toString(tree.seg));

        System.out.println("Query(1, 4): " + tree.query(0, 2, 4, 0, arr.length - 1));

        tree.update(0, 0, arr.length - 1, 2, 10);

        System.out.println("Segment Tree: " + java.util.Arrays.toString(tree.seg));

        System.out.println("Query(1, 4): " + tree.query(0, 1, 4, 0, arr.length - 1));
    }
}
