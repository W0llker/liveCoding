package liveCoding.patternc.Composite;

import java.util.Vector;

public abstract class CompositeDocumentElement extends AbstractDocumentElement {
    private Vector children = new Vector();
    private int cachedCharLength = -1;

    public DocumentElementIF getChild(int index) throws IndexOutOfBoundsException {
        return (DocumentElementIF) children.get(index);
    }

    public synchronized void addChild(DocumentElementIF child) {
        children.add(child);
        ((AbstractDocumentElement) child).setParent(this);
        changeNotification();
    }

    public synchronized void removeChild(AbstractDocumentElement child) {
        if (this == child.getParent()) {
            child.setParent(null);
        }
        children.removeElement(child);
        changeNotification();
    }

    public void changeNotification() {
        cachedCharLength = -1;
        if (getParent() != null) {
            getParent().changeNotification();
        }
    }

    public int getCharLength() {
        int len = 0;
        for (int i = 0; i < children.size(); i++) {
            AbstractDocumentElement thisChild;
            thisChild = (AbstractDocumentElement) children.get(i);
            len += thisChild.getCharLength();
        }
        cachedCharLength = len;
        return len;
    }

}
