package org.java_websocket.exceptions;

// Source file: SourceFile
public class IncompleteHandshakeException extends RuntimeException {
    private static final long serialVersionUID;
    private final int preferredSize;

    public IncompleteHandshakeException() {
        super();
        this.preferredSize = 0;
    }

    public IncompleteHandshakeException(int p0) {
        super();
        this.preferredSize = p0;
    }

    public int getPreferredSize() {
        return this.preferredSize;
    }

}