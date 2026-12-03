package org.java_websocket.exceptions;

// Source file: SourceFile
public class InvalidDataException extends Exception {
    private static final long serialVersionUID;
    private final int closecode;

    public InvalidDataException(int p0) {
        super();
        this.closecode = p0;
    }

    public InvalidDataException(int p0, String p1) {
        super(p1);
        this.closecode = p0;
    }

    public InvalidDataException(int p0, String p1, Throwable p2) {
        super(p1, p2);
        this.closecode = p0;
    }

    public InvalidDataException(int p0, Throwable p1) {
        super(p1);
        this.closecode = p0;
    }

    public int getCloseCode() {
        return this.closecode;
    }

}