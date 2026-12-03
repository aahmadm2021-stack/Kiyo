package org.java_websocket.exceptions;

// Source file: SourceFile
public class InvalidFrameException extends org.java_websocket.exceptions.InvalidDataException {
    private static final long serialVersionUID;

    public InvalidFrameException() {
        super(1002);
    }

    public InvalidFrameException(String p0) {
        super(1002, p0);
    }

    public InvalidFrameException(String p0, Throwable p1) {
        super(1002, p0, p1);
    }

    public InvalidFrameException(Throwable p0) {
        super(1002, p0);
    }

}