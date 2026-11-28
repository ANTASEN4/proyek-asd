import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Sistem rekomendasi pengambilan mata kuliah.
 * Pemakaian: java Main matakuliah.csv prasyarat.csv mhs_xx.txt
 */
public class Main {
    static final String SKRIPSI = "SKR";

    public static void main(String[] args) throws IOException {
        if (args.length != 3) {
            System.out.println("Pemakaian: java Main <matakuliah.csv> <prasyarat.csv> <mhs_xx.txt>");
            return;
        }
        Graph g = new Graph();
        bacaMataKuliah(g, args[0]);
        bacaPrasyarat(g, args[1]);
        String semesterBerikutnya = bacaMahasiswa(g, args[2]);

        LinkedList<MataKuliah> bisa = new LinkedList<>();
        LinkedList<String> belumBisa = new LinkedList<>();
        for (int i = 0; i < g.size(); i++) {
            MataKuliah mk = g.get(i);
            if (mk.lulus || !mk.ditawarkan(semesterBerikutnya)) continue;

            if (mk.kode.equalsIgnoreCase(SKRIPSI)) {
                // Persyaratan khusus: semua MK wajib lain harus sudah lulus
                StringBuilder sisa = new StringBuilder();
                for (int j = 0; j < g.size(); j++) {
                    MataKuliah m = g.get(j);
                    if (m != mk && !m.lulus) sisa.append(sisa.length() == 0 ? "" : ", ").append(m.kode);
                }
                if (sisa.length() == 0) bisa.add(mk);
                else belumBisa.add(mk.kode + ": belum lulus semua MK wajib (" + sisa + ")");
            } else if (g.prasyaratTerpenuhi(mk)) {
                bisa.add(mk);
            } else {
                StringBuilder alasan = new StringBuilder(mk.kode + ": belum lulus ");
                boolean pertama = true;
                for (MataKuliah p : g.prasyaratBelumLulus(mk)) {
                    alasan.append(pertama ? "" : ", ").append(p.kode);
                    pertama = false;
                }
                belumBisa.add(alasan.toString());
            }
        }

        System.out.println("Daftar MK yang bisa diambil:");
        int no = 1, totalSks = 0;
        for (MataKuliah mk : bisa) {
            System.out.printf("%2d. %-5s %-45s %d SKS%n", no++, mk.kode, mk.nama, mk.sks);
            totalSks += mk.sks;
        }
        if (bisa.isEmpty()) System.out.println("(tidak ada)");
        else System.out.println("Total: " + totalSks + " SKS");

        System.out.println();
        System.out.println("Daftar MK yang belum bisa diambil semester depan:");
        for (String s : belumBisa) System.out.println(s);
        if (belumBisa.isEmpty()) System.out.println("(tidak ada)");
    }

    static void bacaMataKuliah(Graph g, String file) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            br.readLine(); // header
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] f = line.split(";");
                g.addVertex(new MataKuliah(f[0].trim(), f[1].trim(),
                        Integer.parseInt(f[2].trim()), Integer.parseInt(f[3].trim()), f[4].trim()));
            }
        }
    }

    static void bacaPrasyarat(Graph g, String file) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            br.readLine(); // header: prasyarat;matakuliah
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] f = line.split(";");
                g.addEdge(f[0].trim(), f[1].trim());
            }
        }
    }

    /** Menandai MK lulus pada graf, mengembalikan semester berikutnya (ganjil/genap). */
    static String bacaMahasiswa(Graph g, String file) throws IOException {
        String semester = null;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                int eq = line.indexOf('=');
                if (eq < 0) continue;
                String key = line.substring(0, eq).trim(), val = line.substring(eq + 1).trim();
                if (key.equalsIgnoreCase("semester_berikutnya")) semester = val;
                else if (key.equalsIgnoreCase("lulus")) {
                    for (String kode : val.split(",")) {
                        if (kode.isBlank()) continue;
                        MataKuliah mk = g.find(kode.trim());
                        if (mk == null) System.err.println("Peringatan: kode MK tidak dikenal: " + kode.trim());
                        else mk.lulus = true;
                    }
                }
            }
        }
        if (semester == null) throw new IllegalArgumentException("semester_berikutnya tidak ada di " + file);
        return semester;
    }
}
