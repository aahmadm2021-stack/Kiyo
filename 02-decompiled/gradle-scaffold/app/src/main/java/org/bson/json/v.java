package org.bson.json;

// Source file: SourceFile
class v implements org.bson.json.p {
    private final String a;
    private int b;
    private boolean c;

    v(String p0) {
        super();
        this.a = p0;
    }

    public void a(int p0) {
        if (p0 <= this.b) {
            this.b = p0;
            return;
        }
        IllegalStateException p0 = new IllegalStateException("mark cannot reset ahead of position, only back");
        throw p0;
    }

    public void b(int p0) {
        return;
    }

    public int c() {
        return this.b;
    }

    public void d(int p0) {
        this.c = 0;
        if (p0 != -1) {
            char v0 = this.a.charAt((this.b + -1));
            if (v0 == p0) {
                this.b = (this.b + -1);
            }
        }
    }

    public int getPosition() {
        return this.b;
    }

    public int read() {
        if (this.c == 0) {
            int v1 = this.a.length();
            if (this.b >= v1) {
                this.c = 1;
                return -1;
            }
            this.b = (this.b + 1);
            char v0 = this.a.charAt(this.b);
            return v0;
        }
        JsonParseException v0 = new JsonParseException("Trying to read past EOF.");
        throw v0;
    }

}