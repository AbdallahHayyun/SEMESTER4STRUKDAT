package MODUL4.TASK1;

import java.util.LinkedList;
import java.util.Queue;

public class StationHierarchy{
    private StationNode root;

    public void setRoot(StationNode root) {
        this.root = root;
    }

    // Mencari stasiun berdasarkan kode secara REKURSIF
    public StationNode findStation(StationNode current, String code) {
        if (current == null) return null;
        if (current.stationCode.equals(code)) return current;

        for (StationNode child : current.children) {
            StationNode found = findStation(child, code);
            if (found != null) return found;
        }
        return null;
    }

    public void addStation(String parentCode, StationNode newNode) {
        StationNode parent = findStation(root, parentCode);
        if (parent != null) {
            parent.addChild(newNode);
        } else {
            System.out.println("Parent dengan kode " + parentCode + " tidak ditemukan!");
        }
    }

    public void removeStation(String code) {
        StationNode target = findStation(root, code);
        if (target != null && target != root) {
            StationNode parent = target.parent;
            // Reassign children ke grandparent (sesuai instruksi opsional)
            for (StationNode child : target.children) {
                parent.addChild(child);
            }
            parent.removeChild(target);
        } else if (target == root) {
            root = null; // Menghapus seluruh jaringan
        }
    }

    // --- TRAVERSALS ---

    public void preOrder(StationNode node) {
        if (node == null) return;
        System.out.println(node);
        for (StationNode child : node.children) preOrder(child);
    }

    public void postOrder(StationNode node) {
        if (node == null) return;
        for (StationNode child : node.children) postOrder(child);
        System.out.println(node);
    }

    public void levelOrder() {
        if (root == null) return;
        Queue<StationNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            StationNode node = queue.poll();
            System.out.println(node);
            queue.addAll(node.children);
        }
    }

    // --- STATS ---

    public int countStations(StationNode node) {
        if (node == null) return 0;
        int count = 1;
        for (StationNode child : node.children) {
            count += countStations(child);
        }
        return count;
    }

    public int getHeight(StationNode node) {
        if (node == null || node.isLeaf()) return 0;
        int maxHeight = 0;
        for (StationNode child : node.children) {
            maxHeight = Math.max(maxHeight, getHeight(child));
        }
        return 1 + maxHeight;
    }
}
