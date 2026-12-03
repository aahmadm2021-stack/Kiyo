package com.onesignal;

import java.text.SimpleDateFormat;
import java.util.Locale;

// Source file: SourceFile
class OneSignalSimpleDateFormat {
    OneSignalSimpleDateFormat() {
        super();
    }

    static java.text.SimpleDateFormat iso8601Format() {
        SimpleDateFormat v0 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        return v0;
    }

}