package org.bson.json;

// Source file: SourceFile
public class JsonParseException extends RuntimeException {
    private static final long serialVersionUID;

    public JsonParseException() {
        super();
    }

    public JsonParseException(String p0) {
        super(p0);
    }

    public JsonParseException(String p0, Object[] p1) {
        String p0 = String.format(p0, p1);
        super(p0);
    }

    public JsonParseException(Throwable p0) {
        super(p0);
    }

}