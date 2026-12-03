package org.bson.types;

// Source file: SourceFile
public class Code implements java.io.Serializable {
    private static final long serialVersionUID;
    private final String code;

    public Code(String p0) {
        super();
        this.code = p0;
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
                boolean p0 = this.code.equals(((Code) p0).code);
                if (p0 == 0) {
                    return 0;
                }
                return 1;
            }
        }
        return 0;
    }

    public String getCode() {
        return this.code;
    }

    public int hashCode() {
        int v0 = this.code.hashCode();
        return v0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("Code{code='");
        v0.append(this.code);
        v0.append(39);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}