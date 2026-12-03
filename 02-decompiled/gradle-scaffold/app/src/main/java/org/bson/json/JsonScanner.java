package org.bson.json;

import org.bson.b0;

// Source file: SourceFile
class JsonScanner {
    private final org.bson.json.p a;

    JsonScanner(String p0) {
        v v0 = new v(p0);
        super(v0);
    }

    JsonScanner(org.bson.json.p p0) {
        super();
        this.a = p0;
    }

    private org.bson.json.y e(char p0) {
        StringBuilder v2 = new StringBuilder();
        v2.append(p0);
        if (p0 != 45) {
            if (p0 != 48) {
            } else {
            }
            int v6 = this.a.read();
            int v8 = JsonScanner$NumberState.SAW_LEADING_MINUS.ordinal();
            switch (JsonScanner$a.b[v8]) {
                case 1: /* branch -> @0x169 */ break;
                case 2: /* branch -> @0x13b */ break;
                case 3: /* branch -> @0x10c */ break;
                case 4: /* branch -> @0xf8 */ break;
                case 5: /* branch -> @0xca */ break;
                case 6: /* branch -> @0xb3 */ break;
                case 7: /* branch -> @0xa5 */ break;
                case 8: /* branch -> @0x81 */ break;
                case 9: /* branch -> @0x40 */ break;
            }
            // array init new char[][7] = { 110, 102, 105, 110, 105, 116, 121 };
            if (0 < 7) {
                if (v6 != new char[][7][0]) {
                } else {
                    v2.append(((char) v6));
                    int v6 = this.a.read();
                    // loop back -> :goto_48
                }
                if (1 != 0) {
                    if (v6 != -1) {
                        if (v6 != 41) {
                            if (v6 != 44) {
                                if (v6 != 93) {
                                if (v6 != 125) {
                                boolean v5 = Character.isWhitespace(v6);
                                if (v5 == 0) { /* -> :cond_75 */ }
                                } else {
                                if (v6 == 41) { /* -> :cond_a1 */ }
                                if (v6 == 44) { /* -> :cond_a1 */ }
                                if (v6 == 93) { /* -> :cond_a1 */ }
                                if (v6 == 125) { /* -> :cond_a1 */ }
                                boolean v1 = Character.isDigit(v6);
                                if (v1 == 0) { /* -> :cond_93 */ }
                                boolean v1 = Character.isWhitespace(v6);
                                if (v1 == 0) { /* -> :cond_9d */ }
                                boolean v1 = Character.isDigit(v6);
                                if (v1 == 0) { /* -> :cond_af */ }
                                if (v6 == 43) { /* -> :cond_c7 */ }
                                if (v6 == 45) { /* -> :cond_c7 */ }
                                boolean v5 = Character.isDigit(v6);
                                if (v5 == 0) { /* -> :cond_c4 */ }
                                if (v6 == -1) { /* -> :cond_f4 */ }
                                if (v6 == 41) { /* -> :cond_f4 */ }
                                if (v6 == 44) { /* -> :cond_f4 */ }
                                if (v6 == new char[][7][0]) { /* -> :cond_f0 */ }
                                if (v6 == 93) { /* -> :cond_f4 */ }
                                if (v6 == (0 + 1)) { /* -> :cond_f0 */ }
                                if (v6 == 125) { /* -> :cond_f4 */ }
                                boolean v1 = Character.isDigit(v6);
                                if (v1 == 0) { /* -> :cond_e2 */ }
                                boolean v1 = Character.isWhitespace(v6);
                                if (v1 == 0) { /* -> :cond_ec */ }
                                boolean v5 = Character.isDigit(v6);
                                if (v5 == 0) { /* -> :cond_103 */ }
                                }
                                if (v6 != -1) {
                                if (v6 == 41) { /* -> :cond_138 */ }
                                if (v6 == 44) { /* -> :cond_138 */ }
                                if (v6 == 1) { /* -> :cond_135 */ }
                                if (v6 == new char[][7][0]) { /* -> :cond_132 */ }
                                if (v6 == 93) { /* -> :cond_138 */ }
                                if (v6 == (0 + 1)) { /* -> :cond_132 */ }
                                if (v6 == 125) { /* -> :cond_138 */ }
                                boolean v1 = Character.isDigit(v6);
                                if (v1 == 0) { /* -> :cond_126 */ }
                                boolean v1 = Character.isWhitespace(v6);
                                if (v1 == 0) { /* -> :cond_12f */ }
                                } else {
                                if (v6 == -1) { /* -> :cond_166 */ }
                                if (v6 == 41) { /* -> :cond_166 */ }
                                if (v6 == 44) { /* -> :cond_166 */ }
                                if (v6 == 1) { /* -> :cond_163 */ }
                                if (v6 == new char[][7][0]) { /* -> :cond_160 */ }
                                if (v6 == 93) { /* -> :cond_166 */ }
                                if (v6 == (0 + 1)) { /* -> :cond_160 */ }
                                if (v6 == 125) { /* -> :cond_166 */ }
                                boolean v1 = Character.isDigit(v6);
                                if (v1 == 0) { /* -> :cond_154 */ }
                                boolean v1 = Character.isWhitespace(v6);
                                if (v1 == 0) { /* -> :cond_15d */ }
                                if (v6 == 48) { /* -> :cond_17e */ }
                                if (v6 == 73) { /* -> :cond_17b */ }
                                boolean v1 = Character.isDigit(v6);
                                if (v1 == 0) { /* -> :cond_178 */ }
                                }
                                int v8 = JsonScanner$NumberState.SAW_LEADING_ZERO.ordinal();
                                if (JsonScanner$a.b[v8] != 10) {
                                if (JsonScanner$a.b[v8] == 11) { /* -> :cond_196 */ }
                                v2.append(((char) v6));
                                // loop back -> :goto_1e
                                this.a.d(((char) v6));
                                String v1 = v2.toString();
                                if (JsonTokenType.DOUBLE != JsonTokenType.DOUBLE) { /* -> :cond_1b1 */ }
                                double v4 = Double.parseDouble(v1);
                                Double v1 = Double.valueOf(v4, JsonTokenType.DOUBLE);
                                y v3 = new y(JsonTokenType.DOUBLE, v1);
                                return v3;
                                long v1 = Long.parseLong(v1);
                                if (Double.compare(v1, -2147483648) < 0) { /* -> :cond_1d1 */ }
                                if (Double.compare(v1, 2147483647) <= 0) { /* -> :cond_1c4 */ }
                                Integer v1 = Integer.valueOf(((int) v1));
                                y v3 = new y(JsonTokenType.INT32, v1);
                                return v3;
                                Long v1 = Long.valueOf(v1, JsonTokenType.DOUBLE);
                                y v3 = new y(JsonTokenType.INT64, v1);
                                return v3;
                                }
                                JsonParseException v1 = new JsonParseException("Invalid JSON number");
                                throw v1;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private org.bson.json.y f() {
        StringBuilder v0 = new StringBuilder();
        StringBuilder v1 = new StringBuilder();
        int v3 = this.a.read();
        int v5 = JsonScanner$RegularExpressionState.IN_PATTERN.ordinal();
        if (JsonScanner$a.a[v5] != 1) {
            if (JsonScanner$a.a[v5] != 2) {
                if (JsonScanner$a.a[v5] != 3) {
                } else {
                    if (v3 != -1) {
                        if (v3 != 41) {
                            if (v3 != 44) {
                                if (v3 != 93) {
                                if (v3 != 105) {
                                if (v3 == 109) { /* -> :cond_55 */ }
                                if (v3 == 115) { /* -> :cond_55 */ }
                                if (v3 == 120) { /* -> :cond_55 */ }
                                if (v3 == 125) { /* -> :cond_58 */ }
                                boolean v2 = Character.isWhitespace(v3);
                                if (v2 == 0) { /* -> :cond_52 */ }
                                } else {
                                if (v3 == -1) { /* -> :cond_6f */ }
                                if (v3 == 47) { /* -> :cond_6c */ }
                                if (v3 == 92) { /* -> :cond_69 */ }
                                }
                                int v5 = JsonScanner$RegularExpressionState.INVALID.ordinal();
                                if (JsonScanner$a.a[v5] != 4) {
                                if (JsonScanner$a.a[v5] == 5) { /* -> :cond_92 */ }
                                int v5 = JsonScanner$RegularExpressionState.INVALID.ordinal();
                                if (JsonScanner$a.a[v5] == 3) { /* -> :cond_8a */ }
                                v0.append(((char) v3));
                                // loop back -> :goto_c
                                if (((char) v3) == 47) { /* -> :cond_c */ }
                                v1.append(((char) ((char) v3)));
                                // loop back -> :goto_c
                                int v2 = this.a.getPosition();
                                Integer v2 = Integer.valueOf(v2);
                                new Object[][1][0] = v2;
                                JsonParseException v0 = new JsonParseException("Invalid JSON regular expression. Position: %d.", new Object[][1]);
                                throw v0;
                                }
                                this.a.d(0);
                                String v0 = v0.toString();
                                String v1 = new Object[][1].toString();
                                b0 v2 = new b0(v0, v1);
                                y v0 = new y(JsonTokenType.REGULAR_EXPRESSION, v2);
                                return v0;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private org.bson.json.y g(char p0) {
        StringBuilder v0 = new StringBuilder();
        int v1 = this.a.read();
        if (v1 != 92) {
            if (v1 == p0) {
                String v0 = v0.toString();
                y p0 = new y(JsonTokenType.STRING, v0);
                return p0;
            }
            if (JsonTokenType.STRING != -1) {
                v0.append(((char) JsonTokenType.STRING));
                int v1 = this.a.read();
                if (v1 != 34) {
                    if (v1 != 39) {
                        if (v1 != 47) {
                            if (v1 != ((char) JsonTokenType.STRING)) {
                                if (v1 != 98) {
                                if (v1 != 102) {
                                if (v1 == 110) { /* -> :cond_ab */ }
                                if (v1 == 114) { /* -> :cond_a5 */ }
                                if (v1 == 116) { /* -> :cond_9f */ }
                                if (v1 != 117) { /* -> :cond_8f */ }
                                int v3 = this.a.read();
                                int v6 = this.a.read();
                                int v7 = this.a.read();
                                int v8 = this.a.read();
                                if (v8 == -1) { /* -> :cond_cc */ }
                                new char[][4][0] = ((char) v3);
                                new char[][4][1] = ((char) v6);
                                new char[][4][2] = ((char) v7);
                                new char[][4][3] = ((char) v8);
                                String v9 = new String(new char[][4]);
                                int v3 = Integer.parseInt(v9, 16);
                                v0.append(((char) v3));
                                Integer v1 = Integer.valueOf(v1);
                                new Object[][1][((char) v8)] = v1;
                                JsonParseException p0 = new JsonParseException("Invalid escape sequence in JSON string '\\%c'.", new Object[][1]);
                                throw p0;
                                new Object[][1].append(9);
                                new Object[][1].append(13);
                                new Object[][1].append(10);
                                } else {
                                new Object[][1].append(12);
                                new Object[][1].append(8);
                                new Object[][1].append(8);
                                new Object[][1].append(((char) v8));
                                new Object[][1].append(((char) v8));
                                new Object[][1].append(((char) v8));
                                }
                                if ("Invalid escape sequence in JSON string '\\%c'." != -1) {
                                // loop back -> :goto_5
                                }
                                JsonParseException p0 = new JsonParseException("End of file in JSON string.");
                                throw p0;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private org.bson.json.y h(char p0) {
        StringBuilder v0 = new StringBuilder();
        v0.append(p0);
        int p0 = this.a.read();
        if (p0 != 36) {
            if (p0 != 95) {
                boolean v1 = Character.isLetterOrDigit(p0);
                if (v1 != 0) {
                } else {
                    this.a.d(p0);
                    String p0 = v0.toString();
                    y v0 = new y(JsonTokenType.UNQUOTED_STRING, p0);
                    return v0;
                }
            }
        }
        v0.append(((char) p0));
        int p0 = this.a.read();
        // loop back -> :goto_e
    }

    public void a(int p0) {
        this.a.b(p0);
    }

    public int b() {
        int v0 = this.a.c();
        return v0;
    }

    public org.bson.json.y c() {
        int v0 = this.a.read();
        if (v0 != -1) {
            boolean v2 = Character.isWhitespace(v0);
            if (v2 != 0) {
                int v0 = this.a.read();
                // loop back -> :goto_6
            }
        }
        if (v0 == -1) {
            y v0 = new y(JsonTokenType.END_OF_FILE, "<eof>");
            return v0;
        }
        if (v0 != 34) {
            if (v0 != 44) {
                if (v0 != 47) {
                    if (v0 != 58) {
                        if (v0 != 91) {
                            if (v0 != 93) {
                                if (v0 != 123) {
                                if (v0 != 125) {
                                switch (v0) {
                                    case 39: /* branch -> @0xe4 */ break;
                                    case 40: /* branch -> @0x99 */ break;
                                    case 41: /* branch -> @0x8f */ break;
                                }
                                if (v0 == 45) { /* -> :cond_89 */ }
                                boolean v1 = Character.isDigit(v0);
                                if (v1 == 0) { /* -> :cond_50 */ }
                                if (v0 == 36) { /* -> :cond_83 */ }
                                if (v0 == 95) { /* -> :cond_83 */ }
                                boolean v1 = Character.isLetter(v0);
                                if (v1 == 0) { /* -> :cond_5f */ }
                                int v1 = this.a.getPosition();
                                this.a.d(v0);
                                Integer v1 = Integer.valueOf(v1);
                                new Object[][2][0] = v1;
                                Integer v0 = Integer.valueOf(v0);
                                new Object[][2][1] = v0;
                                JsonParseException v2 = new JsonParseException("Invalid JSON input. Position: %d. Character: '%c'.", new Object[][2]);
                                throw v2;
                                y v0 = this.h(((char) "Invalid JSON input. Position: %d. Character: '%c'."));
                                return v0;
                                y v0 = this.e(((char) v0));
                                return v0;
                                y v0 = new y(JsonTokenType.RIGHT_PAREN, ")");
                                return v0;
                                y v0 = new y(JsonTokenType.LEFT_PAREN, "(");
                                return v0;
                                }
                                y v0 = new y(JsonTokenType.END_OBJECT, "}");
                                return v0;
                                }
                                y v0 = new y(JsonTokenType.BEGIN_OBJECT, "{");
                                return v0;
                            }
                            y v0 = new y(JsonTokenType.END_ARRAY, "]");
                            return v0;
                        }
                        y v0 = new y(JsonTokenType.BEGIN_ARRAY, "[");
                        return v0;
                    }
                    y v0 = new y(JsonTokenType.COLON, ":");
                    return v0;
                }
                y v0 = this.f();
                return v0;
            }
            y v0 = new y(JsonTokenType.COMMA, ",");
            return v0;
        }
        y v0 = this.g(((char) v0));
        return v0;
    }

    public void d(int p0) {
        this.a.a(p0);
    }

    // === Inner / Anonymous Class: JsonScanner$a ===
    // Source file: SourceFile
    abstract class JsonScanner$a {
        static final int[] a;
        static final int[] b;

        static {
            JsonScanner$NumberState[] v0 = JsonScanner$NumberState.values();
            JsonScanner$a.b = new int[][v0.length];
            try {
                int v2 = JsonScanner$NumberState.SAW_LEADING_MINUS.ordinal();
                new int[][v0.length][v2] = 1;
            }
            catch (NoSuchFieldError e) {
                try {
                    int v3 = JsonScanner$NumberState.SAW_LEADING_ZERO.ordinal();
                    JsonScanner$a.b[v3] = 2;
                }
                catch (NoSuchFieldError e) {
                    try {
                        int v4 = JsonScanner$NumberState.SAW_INTEGER_DIGITS.ordinal();
                        JsonScanner$a.b[v4] = 3;
                    }
                    catch (NoSuchFieldError e) {
                        try {
                            int v5 = JsonScanner$NumberState.SAW_DECIMAL_POINT.ordinal();
                            JsonScanner$a.b[v5] = 4;
                        }
                        catch (NoSuchFieldError e) {
                            try {
                                int v6 = JsonScanner$NumberState.SAW_FRACTION_DIGITS.ordinal();
                                JsonScanner$a.b[v6] = 5;
                            }
                            catch (NoSuchFieldError e) {
                                try {
                                    int v6 = JsonScanner$NumberState.SAW_EXPONENT_LETTER.ordinal();
                                    JsonScanner$a.b[v6] = 6;
                                }
                                catch (NoSuchFieldError e) {
                                    try {
                                    int v6 = JsonScanner$NumberState.SAW_EXPONENT_SIGN.ordinal();
                                    JsonScanner$a.b[v6] = 7;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v6 = JsonScanner$NumberState.SAW_EXPONENT_DIGITS.ordinal();
                                    JsonScanner$a.b[v6] = 8;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v6 = JsonScanner$NumberState.SAW_MINUS_I.ordinal();
                                    JsonScanner$a.b[v6] = 9;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v6 = JsonScanner$NumberState.INVALID.ordinal();
                                    JsonScanner$a.b[v6] = 10;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v6 = JsonScanner$NumberState.DONE.ordinal();
                                    JsonScanner$a.b[v6] = 11;
                                    }
                                    catch (NoSuchFieldError e) {
                                    JsonScanner$RegularExpressionState[] v5 = JsonScanner$RegularExpressionState.values();
                                    JsonScanner$a.a = new int[][v5.length];
                                    try {
                                    int v6 = JsonScanner$RegularExpressionState.IN_PATTERN.ordinal();
                                    new int[][v5.length][v6] = 1;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v5 = JsonScanner$RegularExpressionState.IN_ESCAPE_SEQUENCE.ordinal();
                                    JsonScanner$a.a[v5] = 2;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = JsonScanner$RegularExpressionState.IN_OPTIONS.ordinal();
                                    JsonScanner$a.a[v1] = 3;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = JsonScanner$RegularExpressionState.DONE.ordinal();
                                    JsonScanner$a.a[v1] = 4;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = JsonScanner$RegularExpressionState.INVALID.ordinal();
                                    JsonScanner$a.a[v1] = 5;
                                    }
                                    catch (NoSuchFieldError e) {
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: JsonScanner$NumberState ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lorg/bson/json/JsonScanner$NumberState;>;
    final enum JsonScanner$NumberState {
        private static final org.bson.json.JsonScanner$NumberState[] $VALUES;
        public static final org.bson.json.JsonScanner$NumberState DONE;
        public static final org.bson.json.JsonScanner$NumberState INVALID;
        public static final org.bson.json.JsonScanner$NumberState SAW_DECIMAL_POINT;
        public static final org.bson.json.JsonScanner$NumberState SAW_EXPONENT_DIGITS;
        public static final org.bson.json.JsonScanner$NumberState SAW_EXPONENT_LETTER;
        public static final org.bson.json.JsonScanner$NumberState SAW_EXPONENT_SIGN;
        public static final org.bson.json.JsonScanner$NumberState SAW_FRACTION_DIGITS;
        public static final org.bson.json.JsonScanner$NumberState SAW_INTEGER_DIGITS;
        public static final org.bson.json.JsonScanner$NumberState SAW_LEADING_MINUS;
        public static final org.bson.json.JsonScanner$NumberState SAW_LEADING_ZERO;
        public static final org.bson.json.JsonScanner$NumberState SAW_MINUS_I;

        static {
            JsonScanner$NumberState v0 = new JsonScanner$NumberState("SAW_LEADING_MINUS", 0);
            JsonScanner$NumberState.SAW_LEADING_MINUS = v0;
            JsonScanner$NumberState v1 = new JsonScanner$NumberState("SAW_LEADING_ZERO", 1);
            JsonScanner$NumberState.SAW_LEADING_ZERO = v1;
            JsonScanner$NumberState v3 = new JsonScanner$NumberState("SAW_INTEGER_DIGITS", 2);
            JsonScanner$NumberState.SAW_INTEGER_DIGITS = v3;
            JsonScanner$NumberState v5 = new JsonScanner$NumberState("SAW_DECIMAL_POINT", 3);
            JsonScanner$NumberState.SAW_DECIMAL_POINT = v5;
            JsonScanner$NumberState v7 = new JsonScanner$NumberState("SAW_FRACTION_DIGITS", 4);
            JsonScanner$NumberState.SAW_FRACTION_DIGITS = v7;
            JsonScanner$NumberState v9 = new JsonScanner$NumberState("SAW_EXPONENT_LETTER", 5);
            JsonScanner$NumberState.SAW_EXPONENT_LETTER = v9;
            JsonScanner$NumberState v11 = new JsonScanner$NumberState("SAW_EXPONENT_SIGN", 6);
            JsonScanner$NumberState.SAW_EXPONENT_SIGN = v11;
            JsonScanner$NumberState v13 = new JsonScanner$NumberState("SAW_EXPONENT_DIGITS", 7);
            JsonScanner$NumberState.SAW_EXPONENT_DIGITS = v13;
            JsonScanner$NumberState v15 = new JsonScanner$NumberState("SAW_MINUS_I", 8);
            JsonScanner$NumberState.SAW_MINUS_I = v15;
            JsonScanner$NumberState v14 = new JsonScanner$NumberState("DONE", 9);
            JsonScanner$NumberState.DONE = v14;
            JsonScanner$NumberState v12 = new JsonScanner$NumberState("INVALID", 10);
            JsonScanner$NumberState.INVALID = v12;
            new JsonScanner$NumberState[][11][0] = v0;
            new JsonScanner$NumberState[][11][1] = v1;
            new JsonScanner$NumberState[][11][2] = v3;
            new JsonScanner$NumberState[][11][3] = v5;
            new JsonScanner$NumberState[][11][4] = v7;
            new JsonScanner$NumberState[][11][5] = v9;
            new JsonScanner$NumberState[][11][6] = v11;
            new JsonScanner$NumberState[][11][7] = v13;
            new JsonScanner$NumberState[][11][8] = v15;
            new JsonScanner$NumberState[][11][9] = v14;
            new JsonScanner$NumberState[][11][10] = v12;
            JsonScanner$NumberState.$VALUES = new JsonScanner$NumberState[][11];
        }

        // Signature: ()V
        private JsonScanner$NumberState(String p0, int p1) {
            super(p0, p1);
        }

        public static org.bson.json.JsonScanner$NumberState valueOf(String p0) {
            Enum p0 = Enum.valueOf(JsonScanner$NumberState.class, p0);
            return ((JsonScanner$NumberState) p0);
        }

        public static org.bson.json.JsonScanner$NumberState[] values() {
            Object v0 = JsonScanner$NumberState.$VALUES.clone();
            return ((JsonScanner$NumberState[]) v0);
        }

    }

    // === Inner / Anonymous Class: JsonScanner$RegularExpressionState ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lorg/bson/json/JsonScanner$RegularExpressionState;>;
    final enum JsonScanner$RegularExpressionState {
        private static final org.bson.json.JsonScanner$RegularExpressionState[] $VALUES;
        public static final org.bson.json.JsonScanner$RegularExpressionState DONE;
        public static final org.bson.json.JsonScanner$RegularExpressionState INVALID;
        public static final org.bson.json.JsonScanner$RegularExpressionState IN_ESCAPE_SEQUENCE;
        public static final org.bson.json.JsonScanner$RegularExpressionState IN_OPTIONS;
        public static final org.bson.json.JsonScanner$RegularExpressionState IN_PATTERN;

        static {
            JsonScanner$RegularExpressionState v0 = new JsonScanner$RegularExpressionState("IN_PATTERN", 0);
            JsonScanner$RegularExpressionState.IN_PATTERN = v0;
            JsonScanner$RegularExpressionState v1 = new JsonScanner$RegularExpressionState("IN_ESCAPE_SEQUENCE", 1);
            JsonScanner$RegularExpressionState.IN_ESCAPE_SEQUENCE = v1;
            JsonScanner$RegularExpressionState v3 = new JsonScanner$RegularExpressionState("IN_OPTIONS", 2);
            JsonScanner$RegularExpressionState.IN_OPTIONS = v3;
            JsonScanner$RegularExpressionState v5 = new JsonScanner$RegularExpressionState("DONE", 3);
            JsonScanner$RegularExpressionState.DONE = v5;
            JsonScanner$RegularExpressionState v7 = new JsonScanner$RegularExpressionState("INVALID", 4);
            JsonScanner$RegularExpressionState.INVALID = v7;
            new JsonScanner$RegularExpressionState[][5][0] = v0;
            new JsonScanner$RegularExpressionState[][5][1] = v1;
            new JsonScanner$RegularExpressionState[][5][2] = v3;
            new JsonScanner$RegularExpressionState[][5][3] = v5;
            new JsonScanner$RegularExpressionState[][5][4] = v7;
            JsonScanner$RegularExpressionState.$VALUES = new JsonScanner$RegularExpressionState[][5];
        }

        // Signature: ()V
        private JsonScanner$RegularExpressionState(String p0, int p1) {
            super(p0, p1);
        }

        public static org.bson.json.JsonScanner$RegularExpressionState valueOf(String p0) {
            Enum p0 = Enum.valueOf(JsonScanner$RegularExpressionState.class, p0);
            return ((JsonScanner$RegularExpressionState) p0);
        }

        public static org.bson.json.JsonScanner$RegularExpressionState[] values() {
            Object v0 = JsonScanner$RegularExpressionState.$VALUES.clone();
            return ((JsonScanner$RegularExpressionState[]) v0);
        }

    }
}
