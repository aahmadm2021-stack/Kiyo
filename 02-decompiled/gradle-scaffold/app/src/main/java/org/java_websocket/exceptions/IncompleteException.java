package org.java_websocket.exceptions;

// Source file: SourceFile
public class IncompleteException extends Exception {
    private static final long serialVersionUID;
    private final int preferredSize;

    public IncompleteException(int p0) {
        super();
        this.preferredSize = p0;
    }

    public int getPreferredSize() {
        return this.preferredSize;
    }

}