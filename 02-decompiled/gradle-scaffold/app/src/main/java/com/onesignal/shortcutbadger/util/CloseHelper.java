package com.onesignal.shortcutbadger.util;

import android.database.Cursor;
import java.io.Closeable;

// Source file: SourceFile
public class CloseHelper {
    public CloseHelper() {
        super();
    }

    public static void close(android.database.Cursor p0) {
        if (p0 != 0) {
            boolean v0 = p0.isClosed();
            if (v0 == 0) {
                p0.close();
            }
        }
    }

    public static void closeQuietly(java.io.Closeable p0) {
        if (p0 != 0) {
            try {
                p0.close();
            }
        }
        catch (IOException e) {
        }
    }

}