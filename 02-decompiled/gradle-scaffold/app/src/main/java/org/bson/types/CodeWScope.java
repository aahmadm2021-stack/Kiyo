package org.bson.types;

// Source file: SourceFile
public class CodeWScope extends org.bson.types.Code {
    private static final long serialVersionUID;
    private final org.bson.c scope;

    public CodeWScope(String p0, org.bson.c p1) {
        super(p0);
        this.scope = p1;
    }

    public boolean equals(Object p0) {
        if (p0 == 0) {
            return 0;
        }
        Class v1 = this.getClass();
        Class v2 = p0.getClass();
        if (v1 != v2) {
            return 0;
        }
        String v1 = this.getCode();
        String v2 = ((CodeWScope) p0).getCode();
        boolean v1 = v1.equals(v2);
        if (v1 != 0) {
            boolean p0 = this.scope.equals(((CodeWScope) p0).scope);
            if (p0 != 0) {
            }
        }
        return 1;
    }

    public org.bson.c getScope() {
        return this.scope;
    }

    public int hashCode() {
        String v0 = this.getCode();
        int v0 = v0.hashCode();
        int v1 = this.scope.hashCode();
        return (v0 ^ v1);
    }

}