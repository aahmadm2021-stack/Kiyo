package com.onesignal;

// Source file: SourceFile
class OneSignalDbContract {
    OneSignalDbContract() {
        super();
    }

    // === Inner / Anonymous Class: OneSignalDbContract$InAppMessageTable ===
    // Source file: SourceFile
    abstract class OneSignalDbContract$InAppMessageTable implements android.provider.BaseColumns {
        public static final String COLUMN_CLICK_IDS;
        public static final String COLUMN_DISPLAYED_IN_SESSION;
        public static final String COLUMN_NAME_DISPLAY_QUANTITY;
        public static final String COLUMN_NAME_LAST_DISPLAY;
        public static final String COLUMN_NAME_MESSAGE_ID;
        public static final String TABLE_NAME;

        OneSignalDbContract$InAppMessageTable() {
            super();
        }

    }

    // === Inner / Anonymous Class: OneSignalDbContract$NotificationTable ===
    // Source file: SourceFile
    abstract class OneSignalDbContract$NotificationTable implements android.provider.BaseColumns {
        public static final String COLUMN_NAME_ANDROID_NOTIFICATION_ID;
        public static final String COLUMN_NAME_COLLAPSE_ID;
        public static final String COLUMN_NAME_CREATED_TIME;
        public static final String COLUMN_NAME_DISMISSED;
        public static final String COLUMN_NAME_EXPIRE_TIME;
        public static final String COLUMN_NAME_FULL_DATA;
        public static final String COLUMN_NAME_GROUP_ID;
        public static final String COLUMN_NAME_IS_SUMMARY;
        public static final String COLUMN_NAME_MESSAGE;
        public static final String COLUMN_NAME_NOTIFICATION_ID;
        public static final String COLUMN_NAME_OPENED;
        public static final String COLUMN_NAME_TITLE;
        public static final String INDEX_CREATE_ANDROID_NOTIFICATION_ID;
        public static final String INDEX_CREATE_COLLAPSE_ID;
        public static final String INDEX_CREATE_CREATED_TIME;
        public static final String INDEX_CREATE_EXPIRE_TIME;
        public static final String INDEX_CREATE_GROUP_ID;
        public static final String INDEX_CREATE_NOTIFICATION_ID;
        public static final String TABLE_NAME;

        OneSignalDbContract$NotificationTable() {
            super();
        }

    }
}
