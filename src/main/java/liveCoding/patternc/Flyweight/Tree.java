package liveCoding.patternc.Flyweight;

import java.awt.*;

public class Tree {
    private int x;
    private int y;
    private TreeType type;

    public Tree(TreeType type, int x, int y) {
        this.type = type;
        this.x = x;
        this.y = y;
    }

    public void draw(Graphics g) {
        type.draw(g, x, y);
    }
}
