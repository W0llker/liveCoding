package liveCoding.patternc.Flyweight;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class TreeFactory {
    static Map<String, TreeType> treeTypeMap = new HashMap<>();

    public static TreeType getTreeType(String name, Color color, String otherTreeData) {
        TreeType treeType = treeTypeMap.get(name);
        if(treeType == null) {
            treeType = new TreeType(color, name, otherTreeData);
            treeTypeMap.put(name, treeType);
        }
        return treeType;
    }
}
