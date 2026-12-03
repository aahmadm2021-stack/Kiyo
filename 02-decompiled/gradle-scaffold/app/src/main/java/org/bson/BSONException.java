package org.bson;

// Source file: SourceFile
public class BSONException extends RuntimeException {
    private static final long serialVersionUID;
    private Integer errorCode;

    public BSONException(int p0, String p1) {
        super(p1);
        this.errorCode = 0;
        Integer p0 = Integer.valueOf(p0);
        this.errorCode = p0;
    }

    public BSONException(int p0, String p1, Throwable p2) {
        super(p1, p2);
        this.errorCode = 0;
        Integer p0 = Integer.valueOf(p0);
        this.errorCode = p0;
    }

    public BSONException(String p0) {
        super(p0);
        this.errorCode = 0;
    }

    public BSONException(String p0, Throwable p1) {
        super(p0, p1);
        this.errorCode = 0;
    }

    public Integer getErrorCode() {
        return this.errorCode;
    }

    public boolean hasErrorCode() {
        if (this.errorCode != 0) {
        } else {
        }
        return 0;
    }

}