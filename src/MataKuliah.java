/** Simpul (vertex) pada graf mata kuliah. */
public class MataKuliah {
    final String kode, nama, periode; // periode: Ganjil / Genap / Keduanya
    final int sks, semester;
    /** Adjacency list: daftar MK prasyarat dari MK ini (edge prasyarat -> MK ini). */
    final LinkedList<MataKuliah> prasyarat = new LinkedList<>();
    boolean lulus;

    MataKuliah(String kode, String nama, int sks, int semester, String periode) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.semester = semester;
        this.periode = periode;
    }

    boolean ditawarkan(String semesterBerikutnya) {
        return periode.equalsIgnoreCase("Keduanya") || periode.equalsIgnoreCase(semesterBerikutnya);
    }
}
