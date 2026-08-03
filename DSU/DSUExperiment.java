public class DSUExperiment {

    public static void main(String[] args) {
        DSU dsu = new DSU(5);

        dsu.union(0, 1);
        dsu.union(0, 4);
        dsu.union(1, 3);
        dsu.union(4, 3);
        dsu.union(3, 2);

        for (int i = 0; i < 5; i++) {
            System.out.println(dsu.findParent(i));
        }
    }

}
