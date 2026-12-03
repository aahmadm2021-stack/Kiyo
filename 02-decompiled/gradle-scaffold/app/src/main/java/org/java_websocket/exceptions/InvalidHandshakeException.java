package org.java_websocket.exceptions;

// Source file: SourceFile
public class InvalidHandshakeException extends org.java_websocket.exceptions.InvalidDataException {
    private static final long serialVersionUID;

    public InvalidHandshakeException() {
        super(1002);
    }

    public InvalidHandshakeException(String p0) {
        super(1002, p0);
    }

    public InvalidHandshakeException(String p0, Throwable p1) {
        super(1002, p0, p1);
    }

    public InvalidHandshakeException(Throwable p0) {
        super(1002, p0);
    }

}