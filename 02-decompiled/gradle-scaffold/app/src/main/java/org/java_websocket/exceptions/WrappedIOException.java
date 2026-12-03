package org.java_websocket.exceptions;

// Source file: SourceFile
public class WrappedIOException extends Exception {
    private final transient org.java_websocket.b connection;
    private final java.io.IOException ioException;

    public WrappedIOException(org.java_websocket.b p0, java.io.IOException p1) {
        super();
        this.connection = p0;
        this.ioException = p1;
    }

    public org.java_websocket.b getConnection() {
        return this.connection;
    }

    public java.io.IOException getIOException() {
        return this.ioException;
    }

}