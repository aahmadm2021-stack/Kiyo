package com.getkeepsafe.relinker;

import java.util.Arrays;

// Source file: SourceFile
public class MissingLibraryException extends RuntimeException {
    public MissingLibraryException(String p0, String[] p1, String[] p2) {
        StringBuilder v0 = new StringBuilder();
        v0.append("Could not find '");
        v0.append(p0);
        v0.append("'. Looked for: ");
        String p0 = Arrays.toString(p1);
        v0.append(p0);
        v0.append(", but only found: ");
        String p0 = Arrays.toString(p2);
        v0.append(p0);
        v0.append(".");
        String p0 = v0.toString();
        super(p0);
    }

}