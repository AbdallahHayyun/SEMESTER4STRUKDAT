package MODUL4.TASK2;

// --- 1. Class Employee ---
class Employee implements Comparable<Employee> {
    int employeeId;
    String name;
    String department;

    public Employee(int employeeId, String name, String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
    }

    @Override
    public int compareTo(Employee other) {
        // Bandingkan berdasarkan ID (Syarat BST)
        return Integer.compare(this.employeeId, other.employeeId);
    }

    @Override
    public String toString() {
        return "[" + employeeId + "] " + name + " (" + department + ")";
    }
}

// --- 2. Class BSTNode ---
class BSTNode {
    Employee data;
    BSTNode left, right;

    public BSTNode(Employee data) {
        this.data = data;
        this.left = this.right = null;
    }
}

// --- 3. Class EmployeeBST (Manager Class) ---
class EmployeeBST {
    private BSTNode root;

    // INSERT
    public void insert(Employee emp) {
        root = insertRec(root, emp);
    }
    private BSTNode insertRec(BSTNode root, Employee emp) {
        if (root == null) return new BSTNode(emp);
        if (emp.compareTo(root.data) < 0) root.left = insertRec(root.left, emp);
        else if (emp.compareTo(root.data) > 0) root.right = insertRec(root.right, emp);
        return root;
    }

    // SEARCH
    public Employee search(int id) {
        return searchRec(root, id);
    }
    private Employee searchRec(BSTNode root, int id) {
        if (root == null || root.data.employeeId == id) return (root != null) ? root.data : null;
        if (id < root.data.employeeId) return searchRec(root.left, id);
        return searchRec(root.right, id);
    }

    // MIN & MAX (Perbaikan: Sekarang dua-duanya ada)
    public Employee findMin() {
        if (root == null) return null;
        BSTNode curr = root;
        while (curr.left != null) curr = curr.left; // Mentok ke kiri
        return curr.data;
    }

    public Employee findMax() {
        if (root == null) return null;
        BSTNode curr = root;
        while (curr.right != null) curr = curr.right; // Mentok ke kanan
        return curr.data;
    }

    // DELETE (Menggunakan Inorder Successor)
    public void delete(int id) {
        root = deleteRec(root, id);
    }
    private BSTNode deleteRec(BSTNode root, int id) {
        if (root == null) return null;
        if (id < root.data.employeeId) root.left = deleteRec(root.left, id);
        else if (id > root.data.employeeId) root.right = deleteRec(root.right, id);
        else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;
            // Node dengan 2 anak: ambil nilai terkecil di cabang kanan
            root.data = getMinOfSubtree(root.right);
            root.right = deleteRec(root.right, root.data.employeeId);
        }
        return root;
    }
    private Employee getMinOfSubtree(BSTNode root) {
        Employee minV = root.data;
        while (root.left != null) {
            minV = root.left.data;
            root = root.left;
        }
        return minV;
    }

    // TRAVERSALS (Inorder, Preorder, Postorder)
    public void inorder()
    { System.out.print("Inorder: ");inorderRec(root);System.out.println(); }
    private void inorderRec(BSTNode root) {
        if (root != null) { inorderRec(root.left); System.out.print(root.data.employeeId + " "); inorderRec(root.right); }
    }

    public void preorder() { System.out.print("Preorder: "); preorderRec(root); System.out.println(); }
    private void preorderRec(BSTNode root) {
        if (root != null) { System.out.print(root.data.employeeId + " "); preorderRec(root.left); preorderRec(root.right); }
    }

    public void postorder() { System.out.print("Postorder: "); postorderRec(root); System.out.println(); }
    private void postorderRec(BSTNode root) {
        if (root != null) { postorderRec(root.left); postorderRec(root.right); System.out.print(root.data.employeeId + " "); }
    }
}