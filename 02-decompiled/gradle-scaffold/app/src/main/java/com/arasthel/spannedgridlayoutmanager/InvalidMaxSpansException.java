package com.arasthel.spannedgridlayoutmanager;

// Source file: SourceFile
public final class InvalidMaxSpansException extends RuntimeException {
    public InvalidMaxSpansException(int p0) {
        StringBuilder v0 = new StringBuilder();
        v0.append("Invalid layout spans: ");
        v0.append(p0);
        v0.append(". Span size must be at least 1.");
        String p0 = v0.toString();
        super(p0);
    }

}