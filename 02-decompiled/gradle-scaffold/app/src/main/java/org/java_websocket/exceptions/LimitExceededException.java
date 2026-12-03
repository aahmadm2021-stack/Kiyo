package org.java_websocket.exceptions;

// Source file: SourceFile
public class LimitExceededException extends org.java_websocket.exceptions.InvalidDataException {
    private static final long serialVersionUID;
    private final int limit;

    public LimitExceededException() {
        super(2147483647);
    }

    public LimitExceededException(int p0) {
        super(1009);
        this.limit = p0;
    }

    public LimitExceededException(String p0) {
        super(p0, 2147483647);
    }

    public LimitExceededException(String p0, int p1) {
        super(1009, p0);
        this.limit = p1;
    }

    public int getLimit() {
        return this.limit;
    }

}