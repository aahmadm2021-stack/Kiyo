package org.bson.types;

import gc.a;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.Date;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Object;Ljava/lang/Comparable<Lorg/bson/types/ObjectId;>;Ljava/io/Serializable;
public final class ObjectId implements Comparable, java.io.Serializable {
    private static final char[] HEX_CHARS;
    private static final int LOW_ORDER_THREE_BYTES;
    private static final java.util.concurrent.atomic.AtomicInteger NEXT_COUNTER;
    private static final int OBJECT_ID_LENGTH;
    private static final int RANDOM_VALUE1;
    private static final short RANDOM_VALUE2;
    private static final long serialVersionUID;
    private final int counter;
    private final int randomValue1;
    private final short randomValue2;
    private final int timestamp;

    static {
        SecureRandom v1 = new SecureRandom();
        int v1 = v1.nextInt();
        AtomicInteger v0 = new AtomicInteger(v1);
        ObjectId.NEXT_COUNTER = v0;
        // array init new char[][16] = { 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102 };
        ObjectId.HEX_CHARS = new char[][16];
        try {
            SecureRandom v0 = new SecureRandom();
            int v1 = v0.nextInt(16777216);
            ObjectId.RANDOM_VALUE1 = v1;
            int v0 = v0.nextInt(32768);
            ObjectId.RANDOM_VALUE2 = ((short) v0);
        }
        return;
        catch (Exception e) {
            RuntimeException v1 = new RuntimeException(e);
            throw v1;
        }
    }

    public ObjectId() {
        Date v0 = new Date();
        super(v0);
    }

    public ObjectId(int p0, int p1) {
        super(p0, p1, 1);
    }

    ObjectId(int p0, int p1, int p2) {
        byte[] p0 = ObjectId.legacyToBytes(p0, p1, p2);
        super(p0);
    }

    @Deprecated
    public ObjectId(int p0, int p1, short p2, int p3) {
        this.<init>(p0, p1, p2, p3, 1);
    }

    private ObjectId(int p0, int p1, short p2, int p3, boolean p4) {
        super();
        if ((p1 & -16777216) == 0) {
            if (p4 != 0) {
                if ((p3 & -16777216) == 0) {
                } else {
                    IllegalArgumentException p0 = new IllegalArgumentException("The counter must be between 0 and 16777215 (it must fit in three bytes).");
                    throw p0;
                }
            }
            this.timestamp = p0;
            this.counter = (16777215 & p3);
            this.randomValue1 = "The counter must be between 0 and 16777215 (it must fit in three bytes).";
            this.randomValue2 = p2;
            return;
        }
        IllegalArgumentException p0 = new IllegalArgumentException("The machine identifier must be between 0 and 16777215 (it must fit in three bytes).");
        throw p0;
    }

    private ObjectId(int p0, int p1, boolean p2) {
        this.<init>(p0, ObjectId.RANDOM_VALUE1, ObjectId.RANDOM_VALUE2, p1, p2);
    }

    public ObjectId(String p0) {
        byte[] p0 = ObjectId.parseHexString(p0);
        super(p0);
    }

    public ObjectId(java.nio.ByteBuffer p0) {
        super();
        a.d("buffer", p0);
        int v0 = p0.remaining();
        if (v0 >= 12) {
        } else {
        }
        a.c("buffer.remaining() >=12", 0);
        byte v0 = p0.get();
        byte v1 = p0.get();
        byte v3 = p0.get();
        byte v4 = p0.get();
        int v0 = ObjectId.makeInt(v0, v1, v3, v4);
        this.timestamp = v0;
        byte v0 = p0.get();
        byte v1 = p0.get();
        byte v3 = p0.get();
        int v0 = ObjectId.makeInt(0, v0, v1, v3);
        this.randomValue1 = v0;
        byte v0 = p0.get();
        byte v1 = p0.get();
        short v0 = ObjectId.makeShort(v0, v1);
        this.randomValue2 = v0;
        byte v0 = p0.get();
        byte v1 = p0.get();
        byte p0 = p0.get();
        int p0 = ObjectId.makeInt(0, v0, v1, p0);
        this.counter = p0;
    }

    public ObjectId(java.util.Date p0) {
        int p0 = ObjectId.dateToTimestampSeconds(p0);
        int v0 = ObjectId.NEXT_COUNTER.getAndIncrement();
        super(p0, (v0 & 16777215), 0);
    }

    public ObjectId(java.util.Date p0, int p1) {
        int p0 = ObjectId.dateToTimestampSeconds(p0);
        super(p0, p1, 1);
    }

    @Deprecated
    public ObjectId(java.util.Date p0, int p1, short p2, int p3) {
        int p0 = ObjectId.dateToTimestampSeconds(p0);
        super(p0, p1, p2, p3);
    }

    public ObjectId(byte[] p0) {
        Object v0 = a.d("bytes", p0);
        if (((byte[]) v0).length == 12) {
        } else {
        }
        Object p0 = a.b("bytes has length of 12", p0, 0);
        ByteBuffer p0 = ByteBuffer.wrap(((byte[]) p0));
        super(p0);
    }

    @Deprecated
    public static org.bson.types.ObjectId createFromLegacyFormat(int p0, int p1, int p2) {
        ObjectId v0 = new ObjectId(p0, p1, p2);
        return v0;
    }

    private static int dateToTimestampSeconds(java.util.Date p0) {
        long v0 = p0.getTime();
        return ((int) (v0 / 1000));
    }

    public static org.bson.types.ObjectId get() {
        ObjectId v0 = new ObjectId();
        return v0;
    }

    @Deprecated
    public static int getCurrentCounter() {
        int v0 = ObjectId.NEXT_COUNTER.get();
        return (v0 & 16777215);
    }

    @Deprecated
    public static int getGeneratedMachineIdentifier() {
        return ObjectId.RANDOM_VALUE1;
    }

    @Deprecated
    public static int getGeneratedProcessIdentifier() {
        return ObjectId.RANDOM_VALUE2;
    }

    private static byte int0(int p0) {
        return ((byte) p0);
    }

    private static byte int1(int p0) {
        return ((byte) (p0 >> 8));
    }

    private static byte int2(int p0) {
        return ((byte) (p0 >> 16));
    }

    private static byte int3(int p0) {
        return ((byte) (p0 >> 24));
    }

    public static boolean isValid(String p0) {
        if (p0 != 0) {
            int v0 = p0.length();
            if (v0 != 24) {
                return 0;
            }
            if (0 < v0) {
                char v3 = p0.charAt(0);
                if (v3 >= 48) {
                    if (v3 <= 57) {
                    } else {
                        if (v3 >= 97) {
                            if (v3 <= 102) {
                            } else {
                                if (v3 >= 65) {
                                if (v3 <= 70) {
                                // loop back -> :goto_d
                                }
                                }
                                return 0;
                                return 1;
                                IllegalArgumentException p0 = new IllegalArgumentException();
                                throw p0;
                            }
                        }
                    }
                }
            }
        }
    }

    private static byte[] legacyToBytes(int p0, int p1, int p2) {
        byte v2 = ObjectId.int3(p0);
        new byte[][12][0] = v2;
        byte v2 = ObjectId.int2(p0);
        new byte[][12][1] = v2;
        byte v2 = ObjectId.int1(p0);
        new byte[][12][2] = v2;
        byte p0 = ObjectId.int0(p0);
        new byte[][12][3] = p0;
        byte v1 = ObjectId.int3(p1);
        new byte[][12][4] = v1;
        byte v1 = ObjectId.int2(p1);
        new byte[][12][5] = v1;
        byte v1 = ObjectId.int1(p1);
        new byte[][12][6] = v1;
        byte p1 = ObjectId.int0(p1);
        new byte[][12][7] = p1;
        byte p1 = ObjectId.int3(p2);
        new byte[][12][8] = p1;
        byte p1 = ObjectId.int2(p2);
        new byte[][12][9] = p1;
        byte p1 = ObjectId.int1(p2);
        new byte[][12][10] = p1;
        byte p1 = ObjectId.int0(p2);
        new byte[][12][11] = p1;
        return new byte[][12];
    }

    private static int makeInt(byte p0, byte p1, byte p2, byte p3) {
        return ((((p0 << 24) | ((p1 & 255) << 16)) | ((p2 & 255) << 8)) | (p3 & 255));
    }

    private static short makeShort(byte p0, byte p1) {
        return ((short) (((p0 & 255) << 8) | (p1 & 255)));
    }

    private static byte[] parseHexString(String p0) {
        boolean v0 = ObjectId.isValid(p0);
        if (v0 != 0) {
            if (0 < 12) {
                String v3 = p0.substring((0 * 2), ((0 * 2) + 2));
                int v3 = Integer.parseInt(v3, 16);
                new byte[][12][0] = ((byte) v3);
                // loop back -> :goto_b
            }
            return new byte[][12];
        }
        StringBuilder v1 = new StringBuilder();
        v1.append("invalid hexadecimal representation of an ObjectId: [");
        v1.append(p0);
        v1.append("]");
        String p0 = v1.toString();
        IllegalArgumentException v0 = new IllegalArgumentException(p0);
        throw v0;
    }

    private static byte short0(short p0) {
        return ((byte) p0);
    }

    private static byte short1(short p0) {
        return ((byte) (p0 >> 8));
    }

    public int compareTo(Object p0) {
        int p0 = this.compareTo(((ObjectId) p0));
        return p0;
    }

    public int compareTo(org.bson.types.ObjectId p0) {
        p0.getClass();
        byte[] v0 = this.toByteArray();
        byte[] p0 = p0.toByteArray();
        if (0 < 12) {
            if (v0[0] != p0[0]) {
                if ((v0[0] & 255) < (p0[0] & 255)) {
                } else {
                }
                return 1;
            }
            // loop back -> :goto_d
        }
        return 0;
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return 1;
        }
        if (p0 != 0) {
            Class v3 = p0.getClass();
            if (ObjectId.class != v3) {
            } else {
                if (this.counter != ((ObjectId) p0).counter) {
                    return 0;
                }
                if (this.timestamp != ((ObjectId) p0).timestamp) {
                    return 0;
                }
                if (this.randomValue1 != ((ObjectId) p0).randomValue1) {
                    return 0;
                }
                if (this.randomValue2 != ((ObjectId) p0).randomValue2) {
                    return 0;
                }
                return 1;
            }
        }
        return 0;
    }

    @Deprecated
    public int getCounter() {
        return this.counter;
    }

    public java.util.Date getDate() {
        Date v0 = new Date(((((long) this.timestamp) & 0x00000000ffffffffL) * 1000), v2);
        return v0;
    }

    @Deprecated
    public int getMachineIdentifier() {
        return this.randomValue1;
    }

    @Deprecated
    public short getProcessIdentifier() {
        return this.randomValue2;
    }

    @Deprecated
    public long getTime() {
        return ((((long) this.timestamp) & 0x00000000ffffffffL) * 1000);
    }

    @Deprecated
    public int getTimeSecond() {
        return this.timestamp;
    }

    public int getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return ((((((this.timestamp * 31) + this.counter) * 31) + this.randomValue1) * 31) + this.randomValue2);
    }

    public void putToByteBuffer(java.nio.ByteBuffer p0) {
        a.d("buffer", p0);
        int v0 = p0.remaining();
        if (v0 >= 12) {
        } else {
        }
        a.c("buffer.remaining() >=12", 0);
        byte v0 = ObjectId.int3(this.timestamp);
        p0.put(v0);
        byte v0 = ObjectId.int2(this.timestamp);
        p0.put(v0);
        byte v0 = ObjectId.int1(this.timestamp);
        p0.put(v0);
        byte v0 = ObjectId.int0(this.timestamp);
        p0.put(v0);
        byte v0 = ObjectId.int2(this.randomValue1);
        p0.put(v0);
        byte v0 = ObjectId.int1(this.randomValue1);
        p0.put(v0);
        byte v0 = ObjectId.int0(this.randomValue1);
        p0.put(v0);
        byte v0 = ObjectId.short1(this.randomValue2);
        p0.put(v0);
        byte v0 = ObjectId.short0(this.randomValue2);
        p0.put(v0);
        byte v0 = ObjectId.int2(this.counter);
        p0.put(v0);
        byte v0 = ObjectId.int1(this.counter);
        p0.put(v0);
        byte v0 = ObjectId.int0(this.counter);
        p0.put(v0);
    }

    public byte[] toByteArray() {
        ByteBuffer v0 = ByteBuffer.allocate(12);
        this.putToByteBuffer(v0);
        byte[] v0 = v0.array();
        return v0;
    }

    public String toHexString() {
        byte[] v1 = this.toByteArray();
        if (0 < v1.length) {
            new char[][24][0] = ObjectId.HEX_CHARS[((v1[0] >> 4) & 15)];
            new char[][24][(0 + 1)] = ObjectId.HEX_CHARS[(v1[0] & 15)];
            // loop back -> :goto_b
        }
        String v1 = new String(new char[][24]);
        return v1;
    }

    public String toString() {
        String v0 = this.toHexString();
        return v0;
    }

    @Deprecated
    public String toStringMongod() {
        String v0 = this.toHexString();
        return v0;
    }

}