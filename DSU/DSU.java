import java.util.*;

public class DSU {

    int[] parent;
    int[] size;

    public DSU(int n) {

        parent = new int[n];
        for (int i = 0; i < n; i++)
            parent[i] = i;

        size = new int[n];
        for (int i = 0; i < n; i++)
            size[i] = 1;

    }

    public int findParent(int u) {
        if (parent[u] == u)
            return u;
        return parent[u] = findParent(parent[u]);
    }

    public void union(int u, int v) {

        int uParent = findParent(u);
        int vParent = findParent(v);

        if (uParent == vParent)
            return;

        if (size[uParent] <= size[vParent]) {
            parent[uParent] = vParent;
            size[vParent] += size[uParent];
        } else {
            parent[vParent] = uParent;
            size[uParent] += size[vParent];
        }

    }
}
