package com.arasthel.spannedgridlayoutmanager;

// Source file: SourceFile
public final class InvalidSpanSizeException extends RuntimeException {
    public InvalidSpanSizeException(int p0, int p1) {
        StringBuilder v0 = new StringBuilder();
        v0.append("Invalid item span size: ");
        v0.append(p0);
        v0.append(". Span size must be in the range: (1...");
        v0.append(p1);
        v0.append(41);
        String p0 = v0.toString();
        super(p0);
    }

}