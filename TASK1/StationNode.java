package MODUL4.TASK1;

import java.util.ArrayList;
import java.util.List;

public class StationNode{
    String stationCode;
    String stationName;
    String region;
    List<StationNode> children;
    StationNode parent;

    public StationNode(String stationCode, String stationName, String region) {
        this.stationCode = stationCode;
        this.stationName = stationName;
        this.region = region;
        this.children = new ArrayList<>();
        this.parent = null;
    }

    public void addChild(StationNode child) {
        child.parent = this;
        this.children.add(child);
    }

    public void removeChild(StationNode child) {
        this.children.remove(child);
    }

    public boolean isLeaf() {
        return children.isEmpty();
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s)", stationCode, stationName, region);
    }
}