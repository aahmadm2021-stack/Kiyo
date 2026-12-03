package org.bson.types;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Number;Ljava/lang/Comparable<Lorg/bson/types/Decimal128;>;
public final class Decimal128 extends Number implements Comparable {
    private static final java.math.BigInteger BIG_INT_ONE;
    private static final java.math.BigInteger BIG_INT_TEN;
    private static final java.math.BigInteger BIG_INT_ZERO;
    private static final int EXPONENT_OFFSET;
    private static final long INFINITY_MASK;
    private static final int MAX_BIT_LENGTH;
    private static final int MAX_EXPONENT;
    private static final int MIN_EXPONENT;
    public static final org.bson.types.Decimal128 NEGATIVE_INFINITY;
    private static final java.util.Set NEGATIVE_INFINITY_STRINGS;
    public static final org.bson.types.Decimal128 NEGATIVE_NaN;
    private static final java.util.Set NEGATIVE_NaN_STRINGS;
    public static final org.bson.types.Decimal128 NEGATIVE_ZERO;
    public static final org.bson.types.Decimal128 NaN;
    private static final long NaN_MASK;
    private static final java.util.Set NaN_STRINGS;
    public static final org.bson.types.Decimal128 POSITIVE_INFINITY;
    private static final java.util.Set POSITIVE_INFINITY_STRINGS;
    public static final org.bson.types.Decimal128 POSITIVE_ZERO;
    private static final long SIGN_BIT_MASK;
    private static final long serialVersionUID;
    private final long high;
    private final long low;

    static {
        BigInteger v0 = new BigInteger("10");
        Decimal128.BIG_INT_TEN = v0;
        BigInteger v0 = new BigInteger("1");
        Decimal128.BIG_INT_ONE = v0;
        BigInteger v0 = new BigInteger("0");
        Decimal128.BIG_INT_ZERO = v0;
        List v1 = Collections.singletonList("nan");
        HashSet v0 = new HashSet(v1);
        Decimal128.NaN_STRINGS = v0;
        List v1 = Collections.singletonList("-nan");
        HashSet v0 = new HashSet(v1);
        Decimal128.NEGATIVE_NaN_STRINGS = v0;
        String[] v1 = new String[]{"inf", "+inf", "infinity", "+infinity"};
        List v1 = Arrays.asList(v1);
        HashSet v0 = new HashSet(v1);
        Decimal128.POSITIVE_INFINITY_STRINGS = v0;
        String[] v1 = new String[]{"-inf", "-infinity"};
        List v1 = Arrays.asList(v1);
        HashSet v0 = new HashSet(v1);
        Decimal128.NEGATIVE_INFINITY_STRINGS = v0;
        Decimal128 v0 = Decimal128.fromIEEE754BIDEncoding(2013265920, v1, 0, "inf");
        Decimal128.POSITIVE_INFINITY = v0;
        Decimal128 v0 = Decimal128.fromIEEE754BIDEncoding(-134217728, v1, 0, "inf");
        Decimal128.NEGATIVE_INFINITY = v0;
        Decimal128 v0 = Decimal128.fromIEEE754BIDEncoding(-67108864, v1, 0, "inf");
        Decimal128.NEGATIVE_NaN = v0;
        Decimal128 v0 = Decimal128.fromIEEE754BIDEncoding(2080374784, v1, 0, "inf");
        Decimal128.NaN = v0;
        Decimal128 v0 = Decimal128.fromIEEE754BIDEncoding(809500672, v1, 0, "inf");
        Decimal128.POSITIVE_ZERO = v0;
        Decimal128 v0 = Decimal128.fromIEEE754BIDEncoding(-1337982976, v1, 0, "inf");
        Decimal128.NEGATIVE_ZERO = v0;
    }

    public Decimal128(long p0) {
        BigDecimal v0 = new BigDecimal(p0, p1, MathContext.DECIMAL128);
        super(v0);
    }

    private Decimal128(long p0, long p1) {
        super();
        this.high = p0;
        this.low = p2;
    }

    public Decimal128(java.math.BigDecimal p0) {
        int v0 = p0.signum();
        if (v0 == -1) {
        } else {
        }
        super(p0, 0);
    }

    private Decimal128(java.math.BigDecimal p0, boolean p1) {
        this.<init>();
        BigDecimal v1 = this.clampAndRound(p0);
        int v2 = v1.scale();
        if (Double.compare(((long) (-v2)), -6176) >= 0) {
            if (Double.compare(((long) (-v2)), 6111) <= 0) {
                BigInteger v4 = v1.unscaledValue();
                int v4 = v4.bitLength();
                if (v4 <= 113) {
                    BigInteger v4 = v1.unscaledValue();
                    BigInteger v4 = v4.abs();
                    int v5 = v4.bitLength();
                    int v12 = Math.min(64, v5);
                    if (0 < v12) {
                        boolean v11 = v4.testBit(0);
                        if (v11 != 0) {
                        }
                        // loop back -> :goto_37
                    }
                    if ((1 << 0) < v5) {
                        boolean v8 = v4.testBit((1 << 0));
                        if (v8 != 0) {
                        }
                        // loop back -> :goto_4d
                    }
                    int v1 = v1.signum();
                    if (v1 != -1) {
                        if (p1 != 0) {
                        }
                        this.high = ((((((long) (-v2)) + 6176) << 49) | (0 | (1 << ((1 << 0) + -64)))) | -2147483648);
                        this.low = (0 | (1 << 0));
                        return;
                        StringBuilder v3 = new StringBuilder();
                        v3.append("Unscaled roundedValue is out of range for Decimal128 encoding:");
                        BigInteger v1 = v1.unscaledValue();
                        v3.append(v1);
                        String v1 = v3.toString();
                        AssertionError v2 = new AssertionError(v1);
                        throw v2;
                        StringBuilder v4 = new StringBuilder();
                        v4.append("Exponent is out of range for Decimal128 encoding: ");
                        v4.append(v2, v3);
                        String v2 = v4.toString();
                        AssertionError v1 = new AssertionError(v2);
                        throw v1;
                    }
                }
            }
        }
    }

    private java.math.BigDecimal bigDecimalValueNoNegativeZeroCheck() {
        int v0 = this.getExponent();
        boolean v1 = this.twoHighestCombinationBitsAreSet();
        if (v1 != 0) {
            BigDecimal v0 = BigDecimal.valueOf(0, v2, (-v0));
            return v0;
        }
        boolean v3 = this.isNegative();
        if (v3 != 0) {
        } else {
        }
        byte[] v4 = this.getBytes();
        BigInteger v2 = new BigInteger(1, v4);
        BigDecimal v1 = new BigDecimal(v2, v0);
        return v1;
    }

    private java.math.BigDecimal clampAndRound(java.math.BigDecimal p0) {
        int v0 = p0.scale();
        if ((-v0) > 6111) {
            int v0 = p0.scale();
            BigInteger v1 = p0.unscaledValue();
            boolean v1 = v1.equals(Decimal128.BIG_INT_ZERO);
            if (v1 != 0) {
                BigInteger p0 = p0.unscaledValue();
                BigDecimal v0 = new BigDecimal(p0, -6111);
            } else {
                int v1 = p0.precision();
                if ((v1 + v0) <= 34) {
                    BigInteger v1 = Decimal128.BIG_INT_TEN.pow(v0);
                    BigInteger v3 = p0.unscaledValue();
                    BigInteger v1 = v3.multiply(v1);
                    int p0 = p0.scale();
                    BigDecimal v2 = new BigDecimal(v1, (p0 + v0));
                } else {
                    StringBuilder v1 = new StringBuilder();
                    v1.append("Exponent is out of range for Decimal128 encoding of ");
                    v1.append((p0 + v0));
                    String p0 = v1.toString();
                    NumberFormatException v0 = new NumberFormatException(p0);
                    throw v0;
                    int v0 = p0.scale();
                    if ((-v0) < -6176) {
                        int v0 = p0.scale();
                        int v1 = this.ensureExactRounding(p0, (v0 + -6176));
                        if (v1 == 0) {
                        } else {
                            BigInteger v1 = Decimal128.BIG_INT_TEN.pow((v0 + -6176));
                        }
                        BigInteger v3 = p0.unscaledValue();
                        BigInteger v1 = v3.divide(v1);
                        int p0 = p0.scale();
                        BigDecimal v2 = new BigDecimal(v1, (p0 - (v0 + -6176)));
                    } else {
                        BigDecimal v0 = (p0 - (v0 + -6176)).round(MathContext.DECIMAL128);
                        int v1 = (p0 - (v0 + -6176)).precision();
                        int v2 = v0.precision();
                        if ((v1 - v2) > 0) {
                            this.ensureExactRounding((p0 - (v0 + -6176)), (v1 - v2));
                        }
                    }
                    return v0;
                }
            }
        }
    }

    private int ensureExactRounding(java.math.BigDecimal p0, int p1) {
        BigInteger v0 = p0.unscaledValue();
        BigInteger v0 = v0.abs();
        String v0 = v0.toString();
        int v1 = v0.length();
        int p1 = Math.max(0, (v1 - p1));
        int v2 = v0.length();
        if (p1 < v2) {
            char v2 = v0.charAt(p1);
            if (v2 == 48) {
                // loop back -> :goto_17
            }
            StringBuilder v0 = new StringBuilder();
            v0.append("Conversion to Decimal128 would require inexact rounding of ");
            v0.append(p0);
            String p0 = v0.toString();
            NumberFormatException p1 = new NumberFormatException(p0);
            throw p1;
        }
        return p1;
    }

    public static org.bson.types.Decimal128 fromIEEE754BIDEncoding(long p0, long p1) {
        Decimal128 v0 = new Decimal128(p0, p1, p2, p3);
        return v0;
    }

    private byte[] getBytes() {
        if (14 >= 7) {
            new byte[][15][14] = ((byte) ((int) ((this.low & 255) >>> ((14 - 14) << 3))));
            // loop back -> :goto_9
        }
        if (6 >= 1) {
            new byte[][15][6] = ((byte) ((int) ((this.high & 255) >>> ((6 - 6) << 3))));
            // loop back -> :goto_1f
        }
        new byte[][15][0] = ((byte) ((int) ((this.high & 65536) >>> 48)));
        return new byte[][15];
    }

    private int getExponent() {
        boolean v0 = this.twoHighestCombinationBitsAreSet();
        if (v0 != 0) {
            return (((int) ((this.high & 0x1fffe00000000000L) >>> 47)) + -6176);
        }
        // loop back -> :goto_10
    }

    private boolean hasDifferentSign(java.math.BigDecimal p0) {
        boolean v0 = this.isNegative();
        if (v0 != 0) {
            int p0 = p0.signum();
            if (p0 == 0) {
            } else {
            }
            return 0;
        }
    }

    private boolean isZero(java.math.BigDecimal p0) {
        boolean v0 = this.isNaN();
        if (v0 == 0) {
            boolean v0 = this.isInfinite();
            if (v0 == 0) {
                int p0 = p0.compareTo(BigDecimal.ZERO);
                if (p0 == 0) {
                } else {
                }
                return 0;
            }
        }
    }

    public static org.bson.types.Decimal128 parse(String p0) {
        String v0 = p0.toLowerCase();
        boolean v1 = Decimal128.NaN_STRINGS.contains(v0);
        if (v1 != 0) {
            return Decimal128.NaN;
        }
        boolean v1 = Decimal128.NEGATIVE_NaN_STRINGS.contains(v0);
        if (v1 != 0) {
            return Decimal128.NEGATIVE_NaN;
        }
        boolean v1 = Decimal128.POSITIVE_INFINITY_STRINGS.contains(v0);
        if (v1 != 0) {
            return Decimal128.POSITIVE_INFINITY;
        }
        boolean v0 = Decimal128.NEGATIVE_INFINITY_STRINGS.contains(v0);
        if (v0 != 0) {
            return Decimal128.NEGATIVE_INFINITY;
        }
        BigDecimal v1 = new BigDecimal(Decimal128.NEGATIVE_INFINITY);
        char p0 = Decimal128.NEGATIVE_INFINITY.charAt(0);
        if (p0 == 45) {
        }
        Decimal128 v0 = new Decimal128(v1, 1);
        return v0;
    }

    private String toStringWithBigDecimal() {
        StringBuilder v0 = new StringBuilder();
        BigDecimal v1 = this.bigDecimalValueNoNegativeZeroCheck();
        BigInteger v2 = v1.unscaledValue();
        BigInteger v2 = v2.abs();
        String v2 = v2.toString();
        boolean v3 = this.isNegative();
        if (v3 != 0) {
            v0.append(45);
        }
        int v1 = v1.scale();
        int v3 = v2.length();
        if ((-v1) <= 0) {
            if (((v3 - 1) + (-v1)) >= -6) {
                if ((-v1) == 0) {
                    v0.append(v2);
                } else {
                    int v4 = v2.length();
                    if (((-(-v1)) - v4) >= 0) {
                        v0.append(48);
                        v0.append(46);
                        if (0 < ((-(-v1)) - v4)) {
                            v0.append(48);
                            // loop back -> :goto_4b
                        }
                        int v1 = v2.length();
                        v0.append(v2, 0, v1);
                    } else {
                        v0.append(v2, 0, (-((-(-v1)) - v4)));
                        v0.append(46);
                        v0.append(v2, (-((-(-v1)) - v4)), ((-((-(-v1)) - v4)) - v1));
                        char v1 = v2.charAt(0);
                        v0.append(v1);
                        int v1 = v2.length();
                        if (v1 > (0 + 1)) {
                            v0.append(46);
                            int v1 = v2.length();
                            v0.append(v2, (0 + 1), v1);
                        }
                        v0.append(69);
                        if ((-((-(-v1)) - v4)) > 0) {
                            v0.append(43);
                        }
                        v0.append((-((-(-v1)) - v4)));
                    }
                }
                String v0 = v0.toString();
                return v0;
            }
        }
    }

    private boolean twoHighestCombinationBitsAreSet() {
        if (Double.compare((this.high & 1610612736), 1610612736) == 0) {
        } else {
        }
        return 0;
    }

    public java.math.BigDecimal bigDecimalValue() {
        boolean v0 = this.isNaN();
        if (v0 == 0) {
            boolean v0 = this.isInfinite();
            if (v0 == 0) {
                BigDecimal v0 = this.bigDecimalValueNoNegativeZeroCheck();
                boolean v1 = this.isNegative();
                if (v1 != 0) {
                    int v1 = v0.signum();
                    if (v1 != 0) {
                    } else {
                        ArithmeticException v0 = new ArithmeticException("Negative zero can not be converted to a BigDecimal");
                        throw v0;
                    }
                }
                return v0;
            }
            ArithmeticException v0 = new ArithmeticException("Infinity can not be converted to a BigDecimal");
            throw v0;
        }
        ArithmeticException v0 = new ArithmeticException("NaN can not be converted to a BigDecimal");
        throw v0;
    }

    public int compareTo(Object p0) {
        int p0 = this.compareTo(((Decimal128) p0));
        return p0;
    }

    public int compareTo(org.bson.types.Decimal128 p0) {
        boolean v0 = this.isNaN();
        if (v0 != 0) {
            boolean p0 = p0.isNaN();
            return (p0 ^ 1);
        }
        boolean v0 = this.isInfinite();
        if (v0 != 0) {
            boolean v0 = this.isNegative();
            if (v0 != 0) {
                boolean v0 = (p0 ^ 1).isInfinite();
                if (v0 != 0) {
                    boolean p0 = (p0 ^ 1).isNegative();
                    if (p0 != 0) {
                        return 0;
                    }
                }
                return -1;
            }
            boolean v0 = p0.isNaN();
            if (v0 != 0) {
                return -1;
            }
            boolean v0 = p0.isInfinite();
            if (v0 != 0) {
                boolean p0 = p0.isNegative();
                if (p0 == 0) {
                    return 0;
                }
            }
            return 1;
        }
        BigDecimal v0 = this.bigDecimalValueNoNegativeZeroCheck();
        BigDecimal v4 = p0.bigDecimalValueNoNegativeZeroCheck();
        boolean v5 = this.isZero(v0);
        if (v5 != 0) {
            boolean v5 = p0.isZero(v4);
            if (v5 != 0) {
                boolean v5 = this.hasDifferentSign(v0);
                if (v5 != 0) {
                    boolean p0 = p0.hasDifferentSign(v4);
                    if (p0 != 0) {
                        return 0;
                    }
                    return -1;
                }
                boolean v2 = p0.hasDifferentSign(v4);
                if (v2 != 0) {
                    return 1;
                }
            }
        }
        boolean v2 = p0.isNaN();
        if (v2 != 0) {
            return -1;
        }
        boolean v2 = p0.isInfinite();
        if (v2 != 0) {
            boolean p0 = p0.isNegative();
            if (p0 != 0) {
                return 1;
            }
            return -1;
        }
        int p0 = v0.compareTo(v4);
        return p0;
    }

    public double doubleValue() {
        boolean v0 = this.isNaN();
        if (v0 != 0) {
            return 2146959360;
        }
        boolean v0 = this.isInfinite();
        if (v0 != 0) {
            boolean v0 = this.isNegative();
            if (v0 != 0) {
                return -1048576;
            }
            return 2146435072;
        }
        BigDecimal v0 = this.bigDecimalValueNoNegativeZeroCheck();
        boolean v1 = this.hasDifferentSign(v0);
        if (v1 != 0) {
            return -2147483648;
        }
        double v0 = -2147483648.doubleValue();
        return v0;
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return 1;
        }
        if (p0 != 0) {
            Class v3 = p0.getClass();
            if (Decimal128.class != v3) {
            } else {
                if (Double.compare(this.high, ((Decimal128) p0).high) != 0) {
                    return 0;
                }
                if (Double.compare(this.low, ((Decimal128) p0).low) != 0) {
                    return 0;
                }
                return 1;
            }
        }
        return 0;
    }

    public float floatValue() {
        double v0 = this.doubleValue();
        return ((float) v0);
    }

    public long getHigh() {
        return this.high;
    }

    public long getLow() {
        return this.low;
    }

    public int hashCode() {
        return ((((int) (this.low ^ (this.low >>> 32))) * 31) + ((int) ((this.high >>> 32) ^ this.high)));
    }

    public int intValue() {
        double v0 = this.doubleValue();
        return ((int) v0);
    }

    public boolean isFinite() {
        boolean v0 = this.isInfinite();
        return (v0 ^ 1);
    }

    public boolean isInfinite() {
        if (Double.compare((this.high & 2013265920), 2013265920) == 0) {
        } else {
        }
        return 0;
    }

    public boolean isNaN() {
        if (Double.compare((this.high & 2080374784), 2080374784) == 0) {
        } else {
        }
        return 0;
    }

    public boolean isNegative() {
        if (Double.compare((this.high & -2147483648), -2147483648) == 0) {
        } else {
        }
        return 0;
    }

    public long longValue() {
        double v0 = this.doubleValue();
        return ((long) v0);
    }

    public String toString() {
        boolean v0 = this.isNaN();
        if (v0 != 0) {
            return "NaN";
        }
        boolean v0 = this.isInfinite();
        if (v0 != 0) {
            boolean v0 = this.isNegative();
            if (v0 != 0) {
                return "-Infinity";
            }
            return "Infinity";
        }
        String v0 = this.toStringWithBigDecimal();
        return v0;
    }

}