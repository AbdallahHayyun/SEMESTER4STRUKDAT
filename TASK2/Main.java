package MODUL4.TASK2;

public class Main {
    public static void main(String[] args) {
        EmployeeBST bst = new EmployeeBST();

        // 1. Tambah Data
        bst.insert(new Employee(50, "Budi", "IT"));
        bst.insert(new Employee(30, "Andi", "HR"));
        bst.insert(new Employee(70, "Citra", "Finance"));
        bst.insert(new Employee(20, "Dedi", "Ops"));
        bst.insert(new Employee(40, "Eka", "Marketing"));

        // 2. Cek Min dan Max
        System.out.println("ID Terkecil: " + bst.findMin());
        System.out.println("ID Terbesar: " + bst.findMax());

        // 3. Cek Semua Traversal
        bst.inorder();   // Hasil: 20 30 40 50 70 (Urut!)
        bst.preorder();  // Hasil: 50 30 20 40 70
        bst.postorder(); // Hasil: 20 40 30 70 50

        // 4. Test Search
        Employee s = bst.search(40);
        System.out.println("Cari ID 40: " + (s != null ? s.name : "Tidak ada"));

        // 5. Test Delete
        System.out.println("Menghapus ID 30");
        bst.delete(30);
        bst.inorder(); // Cek lagi, 30 harusnya sudah hilang
    }
}
