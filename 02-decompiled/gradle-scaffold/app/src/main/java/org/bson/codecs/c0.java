package org.bson.codecs;

import gc.a;
import hc.c;
import java.util.Iterator;
import java.util.Set;
import org.bson.BsonType;
import org.bson.codecs.configuration.CodecConfigurationException;

// Source file: SourceFile
public class c0 {
    private final org.bson.codecs.b0 a;
    private final org.bson.codecs.l0[] b;

    public c0(org.bson.codecs.b0 p0, hc.c p1) {
        super();
        this.b = new l0[][256];
        Object v0 = a.d("bsonTypeClassMap", p0);
        this.a = ((b0) v0);
        a.d("codecRegistry", p1);
        Set v0 = p0.c();
        Iterator v0 = v0.iterator();
        catch (CodecConfigurationException e) {
            boolean v1 = v0.hasNext();
            if (v1 != 0) {
                Object v1 = v0.next();
                Class v2 = p0.b(((BsonType) v1));
                if (v2 == 0) { /* -> :cond_20 */ }
                try {
                    int v1 = ((BsonType) v1).getValue();
                    l0 v2 = p1.get(v2);
                    this.b[v1] = v2;
                }
                // loop back -> :goto_20
            }
        }
    }

    public org.bson.codecs.l0 a(org.bson.BsonType p0) {
        int v1 = p0.getValue();
        if (this.b[v1] == 0) {
            Class v0 = this.a.b(p0);
            if (v0 == 0) {
                new Object[][1][0] = p0;
                String p0 = String.format("No class mapped for BSON type %s.", new Object[][1]);
                CodecConfigurationException v0 = new CodecConfigurationException(p0);
                throw v0;
            }
            new Object[][new Object[][1]][0] = v0;
            String v0 = String.format("Can't find a codec for %s.", new Object[][new Object[][1]]);
            CodecConfigurationException p0 = new CodecConfigurationException(v0);
            throw p0;
        }
        return v0;
    }

}