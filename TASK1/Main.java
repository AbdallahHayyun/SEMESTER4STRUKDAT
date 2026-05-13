package MODUL4.TASK1;

public class Main {
    public static void main(String[] args) {
        // 1. Inisialisasi Manager
        StationHierarchy railway = new StationHierarchy();

        // 2. Buat Root (Stasiun Pusat)
        StationNode central = new StationNode("GMR", "Gambir", "Jakarta");
        railway.setRoot(central);

        // 3. Tambah Sub-stasiun (Anak)
        railway.addStation("GMR", new StationNode("MRI", "Manggarai", "Jakarta"));
        railway.addStation("GMR", new StationNode("BKS", "Bekasi", "Jawa Barat"));

        // 4. Tambah stasiun di bawah Manggarai (Cucu)
        railway.addStation("MRI", new StationNode("DRN", "Duren Kalibata", "Jakarta"));

        // 5. Tes Print dengan Pre-Order Traversal
        System.out.println("--- Struktur Stasiun (Pre-Order) ---");
        railway.preOrder(central);

        // 6. Cek Statistik
        System.out.println("\nTotal Stasiun: " + railway.countStations(central));
        System.out.println("Tinggi Pohon: " + railway.getHeight(central));

        // 7. Tes Cari Stasiun
        StationNode search = railway.findStation(central, "BKS");
        if (search != null) {
            System.out.println("\nStasiun ditemukan: " + search.stationName);
        }
    }
}