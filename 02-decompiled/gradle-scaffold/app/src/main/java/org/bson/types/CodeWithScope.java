package org.bson.types;

import org.bson.Document;

// Source file: SourceFile
public class CodeWithScope extends org.bson.types.Code {
    private static final long serialVersionUID;
    private final org.bson.Document scope;

    public CodeWithScope(String p0, org.bson.Document p1) {
        super(p0);
        this.scope = p1;
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return 1;
        }
        if (p0 != 0) {
            Class v2 = this.getClass();
            Class v3 = p0.getClass();
            if (v2 != v3) {
            } else {
                boolean v2 = this.equals(p0);
                if (v2 == 0) {
                    return 0;
                }
                if (this.scope != 0) {
                    boolean p0 = this.scope.equals(((CodeWithScope) p0).scope);
                    if (p0 == 0) {
                        if (p0 != 0) {
                            return 0;
                        }
                    }
                    return 1;
                    return 0;
                }
            }
        }
    }

    public org.bson.Document getScope() {
        return this.scope;
    }

    public int hashCode() {
        String v0 = this.getCode();
        int v0 = v0.hashCode();
        int v1 = this.scope.hashCode();
        return (v0 ^ v1);
    }

}