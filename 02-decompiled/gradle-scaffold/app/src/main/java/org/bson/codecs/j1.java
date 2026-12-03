package org.bson.codecs;

import ic.i;
import java.util.UUID;
import org.bson.BSONException;
import org.bson.BsonBinarySubType;
import org.bson.UuidRepresentation;
import org.bson.a0;
import org.bson.codecs.configuration.CodecConfigurationException;
import org.bson.f;
import org.bson.h0;

// Source file: SourceFile
public abstract class j1 implements org.bson.codecs.l0 {
    private final org.bson.UuidRepresentation a;

    public j1() {
        super();
        this.a = UuidRepresentation.JAVA_LEGACY;
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((UUID) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        UUID p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return UUID.class;
    }

    public java.util.UUID d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        byte p1 = p0.v0();
        byte v0 = BsonBinarySubType.UUID_LEGACY.getValue();
        if (p1 != v0) {
            byte v0 = BsonBinarySubType.UUID_STANDARD.getValue();
            if (p1 == v0) {
            } else {
                BSONException p0 = new BSONException("Unexpected BsonBinarySubType");
                throw p0;
            }
        }
        f p0 = p0.j();
        byte[] p0 = p0.g();
        UUID p0 = i.a(p0, "Unexpected BsonBinarySubType", this.a);
        return p0;
    }

    public void e(org.bson.h0 p0, java.util.UUID p1, org.bson.codecs.u0 p2) {
        if (this.a != UuidRepresentation.UNSPECIFIED) {
            byte[] p1 = i.b(p1, this.a);
            if (this.a == UuidRepresentation.STANDARD) {
                f p2 = new f(BsonBinarySubType.UUID_STANDARD, p1);
                p0.n(p2);
            } else {
                f p2 = new f(BsonBinarySubType.UUID_LEGACY, p1);
                p0.n(p2);
            }
            return;
        }
        CodecConfigurationException p0 = new CodecConfigurationException("The uuidRepresentation has not been specified, so the UUID cannot be encoded.");
        throw p0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("UuidCodec{uuidRepresentation=");
        v0.append(this.a);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}