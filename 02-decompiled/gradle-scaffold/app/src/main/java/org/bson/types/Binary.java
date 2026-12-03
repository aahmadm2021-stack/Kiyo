package org.bson.types;

import java.util.Arrays;
import org.bson.BsonBinarySubType;

// Source file: SourceFile
public class Binary implements java.io.Serializable {
    private static final long serialVersionUID;
    private final byte[] data;
    private final byte type;

    public Binary(byte p0, byte[] p1) {
        super();
        this.type = p0;
        Object p0 = p1.clone();
        this.data = ((byte[]) p0);
    }

    public Binary(org.bson.BsonBinarySubType p0, byte[] p1) {
        byte p0 = p0.getValue();
        super(p0, p1);
    }

    public Binary(byte[] p0) {
        super(BsonBinarySubType.BINARY, p0);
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
                if (this.type != ((Binary) p0).type) {
                    return 0;
                }
                boolean p0 = Arrays.equals(this.data, ((Binary) p0).data);
                if (p0 == 0) {
                    return 0;
                }
                return 1;
            }
        }
        return 0;
    }

    public byte[] getData() {
        Object v0 = this.data.clone();
        return ((byte[]) v0);
    }

    public byte getType() {
        return this.type;
    }

    public int hashCode() {
        int v1 = Arrays.hashCode(this.data);
        return ((this.type * 31) + v1);
    }

    public int length() {
        return this.data.length;
    }

}