package liveCoding.patternc.Composite;

import java.awt.*;

public abstract class AbstractDocumentElement implements DocumentElementIF {
    private Font font;
    private CompositeDocumentElement parent;

    @Override
    public abstract int getCharLength();

    @Override
    public CompositeDocumentElement getParent() {
        return parent;
    }

    public void setParent(CompositeDocumentElement parent) {
        this.parent = parent;
    }

    @Override
    public Font getFont() {
        return font;
    }

    @Override
    public void setFont(Font font) {
        this.font = font;
    }
}
