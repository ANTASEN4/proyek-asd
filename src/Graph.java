/** Graf berarah (DAG) mata kuliah dengan representasi adjacency list. */
public class Graph {
    private MataKuliah[] vertex = new MataKuliah[8];
    private int count;

    public void addVertex(MataKuliah mk) {
        if (count == vertex.length) { // array penuh: gandakan kapasitas
            MataKuliah[] baru = new MataKuliah[vertex.length * 2];
            for (int i = 0; i < count; i++) baru[i] = vertex[i];
            vertex = baru;
        }
        vertex[count++] = mk;
    }

    /** shortcut: pencarian linear O(V), cukup untuk ~40 MK; ganti ke hash table jika data besar. */
    public MataKuliah find(String kode) {
        for (int i = 0; i < count; i++)
            if (vertex[i].kode.equalsIgnoreCase(kode)) return vertex[i];
        return null;
    }

    /** Tambah edge: `prasyarat` harus lulus sebelum mengambil `mk`. */
    public void addEdge(String prasyarat, String mk) {
        MataKuliah p = find(prasyarat), m = find(mk);
        if (p == null || m == null)
            throw new IllegalArgumentException("Kode MK tidak dikenal: " + prasyarat + " -> " + mk);
        m.prasyarat.add(p);
    }

    public int size() { return count; }
    public MataKuliah get(int i) { return vertex[i]; }

    /**
     * DFS ke arah prasyarat; mengumpulkan semua prasyarat (langsung maupun tidak langsung)
     * yang belum lulus, urut post-order (prasyarat paling dasar lebih dulu).
     */
    public LinkedList<MataKuliah> prasyaratBelumLulus(MataKuliah mk) {
        LinkedList<MataKuliah> hasil = new LinkedList<>();
        dfs(mk, hasil);
        return hasil;
    }

    private void dfs(MataKuliah mk, LinkedList<MataKuliah> hasil) {
        for (MataKuliah p : mk.prasyarat) {
            if (p.lulus || hasil.contains(p)) continue;
            dfs(p, hasil);
            hasil.add(p);
        }
    }

    /** Bisa diambil jika semua prasyarat langsung sudah lulus. */
    public boolean prasyaratTerpenuhi(MataKuliah mk) {
        for (MataKuliah p : mk.prasyarat)
            if (!p.lulus) return false;
        return true;
    }
}
