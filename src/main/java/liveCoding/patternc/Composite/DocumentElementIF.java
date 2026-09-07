package liveCoding.patternc.Composite;

import java.awt.*;
import java.io.IOException;

public interface DocumentElementIF {
    public CompositeDocumentElement getParent();

    public Font getFont();

    public void setFont(Font font);

    public int getCharLength();
}
