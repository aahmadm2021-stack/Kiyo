package org.bson.types;

import java.util.Date;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Object;Ljava/lang/Comparable<Lorg/bson/types/BSONTimestamp;>;Ljava/io/Serializable;
public final class BSONTimestamp implements Comparable, java.io.Serializable {
    private static final long serialVersionUID;
    private final int inc;
    private final java.util.Date time;

    public BSONTimestamp() {
        super();
        this.inc = 0;
        this.time = 0;
    }

    public BSONTimestamp(int p0, int p1) {
        super();
        Date v0 = new Date((((long) p0) * 1000), v2);
        this.time = v0;
        this.inc = p1;
    }

    public int compareTo(Object p0) {
        int p0 = this.compareTo(((BSONTimestamp) p0));
        return p0;
    }

    public int compareTo(org.bson.types.BSONTimestamp p0) {
        int v0 = this.getTime();
        int v1 = p0.getTime();
        if (v0 != v1) {
            int v0 = this.getTime();
            int p0 = p0.getTime();
            return (v0 - p0);
        }
        int v0 = this.getInc();
        int p0 = p0.getInc();
        // loop back -> :goto_12
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return 1;
        }
        if ((p0 instanceof BSONTimestamp) != 0) {
            int v1 = this.getTime();
            int v3 = ((BSONTimestamp) p0).getTime();
            if (v1 == v3) {
                int v1 = this.getInc();
                int p0 = ((BSONTimestamp) p0).getInc();
                if (v1 == p0) {
                } else {
                }
                return 0;
                return 0;
            }
        }
    }

    public int getInc() {
        return this.inc;
    }

    public int getTime() {
        if (this.time == 0) {
            return 0;
        }
        long v0 = 0.getTime();
        return ((int) (v0 / 1000));
    }

    public int hashCode() {
        int v1 = this.getTime();
        return (((this.inc + 31) * 31) + v1);
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("TS time:");
        v0.append(this.time);
        v0.append(" inc:");
        v0.append(this.inc);
        String v0 = v0.toString();
        return v0;
    }

}