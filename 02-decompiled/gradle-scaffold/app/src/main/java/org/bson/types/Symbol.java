package org.bson.types;

// Source file: SourceFile
public class Symbol implements java.io.Serializable {
    private static final long serialVersionUID;
    private final String symbol;

    public Symbol(String p0) {
        super();
        this.symbol = p0;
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
                boolean p0 = this.symbol.equals(((Symbol) p0).symbol);
                if (p0 == 0) {
                    return 0;
                }
                return 1;
            }
        }
        return 0;
    }

    public String getSymbol() {
        return this.symbol;
    }

    public int hashCode() {
        int v0 = this.symbol.hashCode();
        return v0;
    }

    public String toString() {
        return this.symbol;
    }

}