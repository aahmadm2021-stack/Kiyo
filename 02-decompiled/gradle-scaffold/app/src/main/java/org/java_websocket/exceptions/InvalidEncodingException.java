package org.java_websocket.exceptions;

// Source file: SourceFile
public class InvalidEncodingException extends RuntimeException {
    private final java.io.UnsupportedEncodingException encodingException;

    public InvalidEncodingException(java.io.UnsupportedEncodingException p0) {
        super();
        if (p0 != 0) {
            this.encodingException = p0;
            return;
        }
        IllegalArgumentException p0 = new IllegalArgumentException();
        throw p0;
    }

    public java.io.UnsupportedEncodingException getEncodingException() {
        return this.encodingException;
    }

}