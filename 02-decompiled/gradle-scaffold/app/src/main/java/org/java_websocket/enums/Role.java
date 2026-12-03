package org.java_websocket.enums;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Enum<Lorg/java_websocket/enums/Role;>;
public final enum Role {
    private static final org.java_websocket.enums.Role[] $VALUES;
    public static final org.java_websocket.enums.Role CLIENT;
    public static final org.java_websocket.enums.Role SERVER;

    static {
        Role v0 = new Role("CLIENT", 0);
        Role.CLIENT = v0;
        Role v1 = new Role("SERVER", 1);
        Role.SERVER = v1;
        new Role[][2][0] = v0;
        new Role[][2][1] = v1;
        Role.$VALUES = new Role[][2];
    }

    // Signature: ()V
    private Role(String p0, int p1) {
        super(p0, p1);
    }

    public static org.java_websocket.enums.Role valueOf(String p0) {
        Enum p0 = Enum.valueOf(Role.class, p0);
        return ((Role) p0);
    }

    public static org.java_websocket.enums.Role[] values() {
        Object v0 = Role.$VALUES.clone();
        return ((Role[]) v0);
    }

}