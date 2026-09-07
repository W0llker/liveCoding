package liveCoding.patternc.Flyweight;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Forest extends JFrame {
    private List<Tree> trees = new ArrayList<>();

    public void plantTree(int x, int y, String name, Color otherTreeData, String color) {
        TreeType treeType = TreeFactory.getTreeType(name, otherTreeData, color);
        Tree tree = new Tree(treeType, x, y);
        trees.add(tree);
    }

    @Override
    public void paint(Graphics g) {
        for (Tree tree : trees) {
            tree.draw(g);
        }
    }
}
