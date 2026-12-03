package com.onesignal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.SystemClock;
import com.onesignal.outcomes.data.OSOutcomeTableProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// Source file: SourceFile
class OneSignalDbHelper extends android.database.sqlite.SQLiteOpenHelper implements com.onesignal.OneSignalDb {
    private static final String COMMA_SEP;
    private static final String DATABASE_NAME;
    static final int DATABASE_VERSION;
    private static final int DB_OPEN_RETRY_BACKOFF;
    private static final int DB_OPEN_RETRY_MAX;
    private static final String FLOAT_TYPE;
    private static final String INTEGER_PRIMARY_KEY_TYPE;
    private static final String INT_TYPE;
    private static final Object LOCK;
    protected static final String SQL_CREATE_ENTRIES;
    private static final String SQL_CREATE_IN_APP_MESSAGE_ENTRIES;
    protected static final String[] SQL_INDEX_ENTRIES;
    private static final String TEXT_TYPE;
    private static final String TIMESTAMP_TYPE;
    private static com.onesignal.OSLogger logger;
    private static com.onesignal.outcomes.data.OSOutcomeTableProvider outcomeTableProvider;
    private static com.onesignal.OneSignalDbHelper sInstance;

    static {
        Object v0 = new Object();
        OneSignalDbHelper.LOCK = v0;
        String[] v0 = new String[]{"CREATE INDEX notification_notification_id_idx ON notification(notification_id); ", "CREATE INDEX notification_android_notification_id_idx ON notification(android_notification_id); ", "CREATE INDEX notification_group_id_idx ON notification(group_id); ", "CREATE INDEX notification_collapse_id_idx ON notification(collapse_id); ", "CREATE INDEX notification_created_time_idx ON notification(created_time); ", "CREATE INDEX notification_expire_time_idx ON notification(expire_time); "};
        OneSignalDbHelper.SQL_INDEX_ENTRIES = v0;
        OSLogWrapper v0 = new OSLogWrapper();
        OneSignalDbHelper.logger = v0;
        OSOutcomeTableProvider v0 = new OSOutcomeTableProvider();
        OneSignalDbHelper.outcomeTableProvider = v0;
    }

    OneSignalDbHelper(android.content.Context p0) {
        int v1 = OneSignalDbHelper.getDbVersion();
        super(p0, "OneSignal.db", 0, v1);
    }

    private static int getDbVersion() {
        return 8;
    }

    public static com.onesignal.OneSignalDbHelper getInstance(android.content.Context p0) {
        if (OneSignalDbHelper.sInstance == 0) {
            synchronized (OneSignalDbHelper.LOCK) {
                try {
                    if (OneSignalDbHelper.sInstance == 0) {
                        Context p0 = p0.getApplicationContext();
                        OneSignalDbHelper v1 = new OneSignalDbHelper(p0);
                        OneSignalDbHelper.sInstance = v1;
                    }
                }
                catch (Throwable e) {
                }
            }
            throw e;
        }
        return OneSignalDbHelper.sInstance;
    }

    private android.database.sqlite.SQLiteDatabase getSQLiteDatabase() {
        synchronized (OneSignalDbHelper.LOCK) {
            try {
                SQLiteDatabase v1 = this.getWritableDatabase();
            }
            try {
            }
            return v1;
            catch (Throwable e) {
                catch (Throwable e) {
                    catch (SQLiteDatabaseLockedException e) {
                        catch (SQLiteCantOpenDatabaseException e) {
                            throw e;
                        }
                    }
                    throw e;
                }
            }
        }
    }

    private android.database.sqlite.SQLiteDatabase getSQLiteDatabaseWithRetries() {
        synchronized (OneSignalDbHelper.LOCK) {
            try {
                SQLiteDatabase v1 = this.getSQLiteDatabase();
            }
            try {
            }
            return v1;
            catch (Throwable e) {
                catch (Throwable e) {
                    catch (SQLiteDatabaseLockedException e) {
                        catch (SQLiteCantOpenDatabaseException e) {
                            if (e == 0) {
                            }
                            if ((0 + 1) < 5) {
                                SystemClock.sleep(((long) ((0 + 1) * 400)), v4);
                                // loop back -> :goto_5
                            }
                            throw e;
                        }
                    }
                    throw e;
                }
            }
        }
    }

    private void internalOnUpgrade(android.database.sqlite.SQLiteDatabase p0, int p1) {
        if (p1 < 2) {
            OneSignalDbHelper.upgradeToV2(p0);
        }
        if (p1 < 3) {
            OneSignalDbHelper.upgradeToV3(p0);
        }
        if (p1 < 4) {
            OneSignalDbHelper.upgradeToV4(p0);
        }
        if (p1 < 5) {
            OneSignalDbHelper.upgradeToV5(p0);
        }
        if (p1 == 5) {
            OneSignalDbHelper.upgradeFromV5ToV6(p0);
        }
        if (p1 < 7) {
            OneSignalDbHelper.upgradeToV7(p0);
        }
        if (p1 < 8) {
            this.upgradeToV8(p0);
        }
    }

    static StringBuilder recentUninteractedWithNotificationsWhere() {
        OSTime v0 = OneSignal.getTime();
        long v0 = v0.getCurrentTimeMillis();
        StringBuilder v5 = new StringBuilder();
        v5.append("created_time > ");
        v5.append(((v0 / 1000) - 604800), v3);
        v5.append(" AND ");
        v5.append("dismissed");
        v5.append(" = 0 AND ");
        v5.append("opened");
        v5.append(" = 0 AND ");
        v5.append("is_summary");
        v5.append(" = 0");
        String v2 = v5.toString();
        StringBuilder v4 = new StringBuilder(v2);
        OSRemoteParamController v2 = OneSignal.getRemoteParamController();
        boolean v2 = v2.isRestoreTTLFilterActive();
        if (v2 != 0) {
            StringBuilder v2 = new StringBuilder();
            v2.append(" AND expire_time > ");
            v2.append((v0 / 1000), v1);
            String v0 = v2.toString();
            v4.append(v0);
        }
        return v4;
    }

    private static void safeExecSQL(android.database.sqlite.SQLiteDatabase p0, String p1) {
        try {
            p0.execSQL(p1);
        }
        catch (SQLiteException e) {
            e.printStackTrace();
        }
    }

    private static void upgradeFromV5ToV6(android.database.sqlite.SQLiteDatabase p0) {
        OneSignalDbHelper.outcomeTableProvider.upgradeOutcomeTableRevision1To2(p0);
    }

    private static void upgradeToV2(android.database.sqlite.SQLiteDatabase p0) {
        OneSignalDbHelper.safeExecSQL(p0, "ALTER TABLE notification ADD COLUMN collapse_id TEXT;");
        OneSignalDbHelper.safeExecSQL(p0, "CREATE INDEX notification_group_id_idx ON notification(group_id); ");
    }

    private static void upgradeToV3(android.database.sqlite.SQLiteDatabase p0) {
        OneSignalDbHelper.safeExecSQL(p0, "ALTER TABLE notification ADD COLUMN expire_time TIMESTAMP;");
        OneSignalDbHelper.safeExecSQL(p0, "UPDATE notification SET expire_time = created_time + 259200;");
        OneSignalDbHelper.safeExecSQL(p0, "CREATE INDEX notification_expire_time_idx ON notification(expire_time); ");
    }

    private static void upgradeToV4(android.database.sqlite.SQLiteDatabase p0) {
        OneSignalDbHelper.safeExecSQL(p0, "CREATE TABLE outcome (_id INTEGER PRIMARY KEY,notification_ids TEXT,name TEXT,session TEXT,params TEXT,timestamp TIMESTAMP);");
    }

    private static void upgradeToV5(android.database.sqlite.SQLiteDatabase p0) {
        OneSignalDbHelper.safeExecSQL(p0, "CREATE TABLE cached_unique_outcome_notification (_id INTEGER PRIMARY KEY,notification_id TEXT,name TEXT);");
        OneSignalDbHelper.upgradeFromV5ToV6(p0);
    }

    private static void upgradeToV7(android.database.sqlite.SQLiteDatabase p0) {
        OneSignalDbHelper.safeExecSQL(p0, "CREATE TABLE in_app_message (_id INTEGER PRIMARY KEY,display_quantity INTEGER,last_display INTEGER,message_id TEXT,displayed_in_session INTEGER,click_ids TEXT);");
    }

    private void upgradeToV8(android.database.sqlite.SQLiteDatabase p0) {
        OneSignalDbHelper.outcomeTableProvider.upgradeOutcomeTableRevision2To3(p0);
        OneSignalDbHelper.outcomeTableProvider.upgradeCacheOutcomeTableRevision1To2(p0);
    }

    public void delete(String p0, String p1, String[] p2) {
        synchronized (OneSignalDbHelper.LOCK) {
            try {
                SQLiteDatabase v1 = this.getSQLiteDatabaseWithRetries();
            }
            try {
                v1.beginTransaction();
                v1.delete(p0, p1, p2);
                v1.setTransactionSuccessful();
            }
            try {
                v1.endTransaction();
            }
            catch (SQLiteException e) {
                try {
                    OneSignalDbHelper.logger.error("Error closing transaction! ", e);
                    catch (IllegalStateException e) {
                        OneSignalDbHelper.logger.error("Error closing transaction! ", e);
                    }
                    catch (Throwable e) {
                        catch (Throwable e) {
                            catch (Throwable e) {
                                catch (IllegalStateException e) {
                                try {
                                StringBuilder v4 = new StringBuilder();
                                v4.append("Error under delete transaction under table: ");
                                v4.append(e);
                                v4.append(" with whereClause: ");
                                v4.append(OneSignalDbHelper.logger);
                                v4.append(" and whereArgs: ");
                                v4.append("Error closing transaction! ");
                                String p0 = v4.toString();
                                OneSignalDbHelper.logger.error(p0, e);
                                }
                                if (v1 != 0) {
                                try {
                                v1.endTransaction();
                                }
                                catch (SQLiteException e) {
                                try {
                                // loop back -> :goto_1a
                                catch (IllegalStateException e) {
                                }
                                // loop back -> :goto_24
                                catch (SQLiteException e) {
                                try {
                                StringBuilder v4 = new StringBuilder();
                                v4.append("Error deleting on table: ");
                                v4.append(e);
                                v4.append(" with whereClause: ");
                                v4.append(OneSignalDbHelper.logger);
                                v4.append(" and whereArgs: ");
                                v4.append("Error closing transaction! ");
                                String p0 = v4.toString();
                                OneSignalDbHelper.logger.error(p0, e);
                                }
                                if (v1 == 0) { /* -> :cond_9e */ }
                                try {
                                v1.endTransaction();
                                }
                                catch (SQLiteException e) {
                                try {
                                // loop back -> :goto_1a
                                catch (IllegalStateException e) {
                                // loop back -> :goto_24
                                }
                                }
                                return;
                                if (v1 == 0) { /* -> :cond_b7 */ }
                                try {
                                v1.endTransaction();
                                }
                                catch (SQLiteException e) {
                                try {
                                OneSignalDbHelper.logger.error("Error closing transaction! ", e);
                                catch (IllegalStateException e) {
                                OneSignalDbHelper.logger.error("Error closing transaction! ", e);
                                throw e;
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                }
                                }
                                throw e;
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
                    }
                }
            }
        }
    }

    public void insert(String p0, String p1, android.content.ContentValues p2) {
        synchronized (OneSignalDbHelper.LOCK) {
            try {
                SQLiteDatabase v1 = this.getSQLiteDatabaseWithRetries();
            }
            try {
                v1.beginTransaction();
                v1.insert(p0, p1, p2);
                v1.setTransactionSuccessful();
            }
            try {
                v1.endTransaction();
            }
            catch (SQLiteException e) {
                try {
                    OneSignalDbHelper.logger.error("Error closing transaction! ", e);
                    catch (IllegalStateException e) {
                        OneSignalDbHelper.logger.error("Error closing transaction! ", e);
                    }
                    catch (Throwable e) {
                        catch (Throwable e) {
                            catch (Throwable e) {
                                catch (IllegalStateException e) {
                                try {
                                StringBuilder v4 = new StringBuilder();
                                v4.append("Error under inserting transaction under table: ");
                                v4.append(e);
                                v4.append(" with nullColumnHack: ");
                                v4.append(OneSignalDbHelper.logger);
                                v4.append(" and values: ");
                                v4.append("Error closing transaction! ");
                                String p0 = v4.toString();
                                OneSignalDbHelper.logger.error(p0, e);
                                }
                                if (v1 != 0) {
                                try {
                                v1.endTransaction();
                                }
                                catch (SQLiteException e) {
                                try {
                                // loop back -> :goto_1a
                                catch (IllegalStateException e) {
                                }
                                // loop back -> :goto_24
                                catch (SQLiteException e) {
                                try {
                                StringBuilder v4 = new StringBuilder();
                                v4.append("Error inserting on table: ");
                                v4.append(e);
                                v4.append(" with nullColumnHack: ");
                                v4.append(OneSignalDbHelper.logger);
                                v4.append(" and values: ");
                                v4.append("Error closing transaction! ");
                                String p0 = v4.toString();
                                OneSignalDbHelper.logger.error(p0, e);
                                }
                                if (v1 == 0) { /* -> :cond_9e */ }
                                try {
                                v1.endTransaction();
                                }
                                catch (SQLiteException e) {
                                try {
                                // loop back -> :goto_1a
                                catch (IllegalStateException e) {
                                // loop back -> :goto_24
                                }
                                }
                                return;
                                if (v1 == 0) { /* -> :cond_b7 */ }
                                try {
                                v1.endTransaction();
                                }
                                catch (SQLiteException e) {
                                try {
                                OneSignalDbHelper.logger.error("Error closing transaction! ", e);
                                catch (IllegalStateException e) {
                                OneSignalDbHelper.logger.error("Error closing transaction! ", e);
                                throw e;
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                }
                                }
                                throw e;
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
                    }
                }
            }
        }
    }

    public void insertOrThrow(String p0, String p1, android.content.ContentValues p2) {
        synchronized (OneSignalDbHelper.LOCK) {
            try {
                SQLiteDatabase v1 = this.getSQLiteDatabaseWithRetries();
            }
            try {
                v1.beginTransaction();
                v1.insertOrThrow(p0, p1, p2);
                v1.setTransactionSuccessful();
            }
            try {
                v1.endTransaction();
            }
            catch (SQLiteException e) {
                try {
                    OneSignalDbHelper.logger.error("Error closing transaction! ", e);
                    catch (IllegalStateException e) {
                        OneSignalDbHelper.logger.error("Error closing transaction! ", e);
                    }
                    catch (Throwable e) {
                        catch (Throwable e) {
                            catch (Throwable e) {
                                catch (IllegalStateException e) {
                                try {
                                StringBuilder v4 = new StringBuilder();
                                v4.append("Error under inserting or throw transaction under table: ");
                                v4.append(e);
                                v4.append(" with nullColumnHack: ");
                                v4.append(OneSignalDbHelper.logger);
                                v4.append(" and values: ");
                                v4.append("Error closing transaction! ");
                                String p0 = v4.toString();
                                OneSignalDbHelper.logger.error(p0, e);
                                }
                                if (v1 != 0) {
                                try {
                                v1.endTransaction();
                                }
                                catch (SQLiteException e) {
                                try {
                                // loop back -> :goto_1a
                                catch (IllegalStateException e) {
                                }
                                // loop back -> :goto_24
                                catch (SQLiteException e) {
                                try {
                                StringBuilder v4 = new StringBuilder();
                                v4.append("Error inserting or throw on table: ");
                                v4.append(e);
                                v4.append(" with nullColumnHack: ");
                                v4.append(OneSignalDbHelper.logger);
                                v4.append(" and values: ");
                                v4.append("Error closing transaction! ");
                                String p0 = v4.toString();
                                OneSignalDbHelper.logger.error(p0, e);
                                }
                                if (v1 == 0) { /* -> :cond_9e */ }
                                try {
                                v1.endTransaction();
                                }
                                catch (SQLiteException e) {
                                try {
                                // loop back -> :goto_1a
                                catch (IllegalStateException e) {
                                // loop back -> :goto_24
                                }
                                }
                                return;
                                if (v1 == 0) { /* -> :cond_b7 */ }
                                try {
                                v1.endTransaction();
                                }
                                catch (SQLiteException e) {
                                try {
                                OneSignalDbHelper.logger.error("Error closing transaction! ", e);
                                catch (IllegalStateException e) {
                                OneSignalDbHelper.logger.error("Error closing transaction! ", e);
                                throw e;
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                }
                                }
                                throw e;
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
                    }
                }
            }
        }
    }

    public void onCreate(android.database.sqlite.SQLiteDatabase p0) {
        synchronized (OneSignalDbHelper.LOCK) {
            try {
                p0.execSQL("CREATE TABLE notification (_id INTEGER PRIMARY KEY,notification_id TEXT,android_notification_id INTEGER,group_id TEXT,collapse_id TEXT,is_summary INTEGER DEFAULT 0,opened INTEGER DEFAULT 0,dismissed INTEGER DEFAULT 0,title TEXT,message TEXT,full_data TEXT,created_time TIMESTAMP DEFAULT (strftime('%s', 'now')),expire_time TIMESTAMP);");
                p0.execSQL("CREATE TABLE outcome (_id INTEGER PRIMARY KEY,notification_influence_type TEXT,iam_influence_type TEXT,notification_ids TEXT,iam_ids TEXT,name TEXT,timestamp TIMESTAMP,weight FLOAT);");
                p0.execSQL("CREATE TABLE cached_unique_outcome (_id INTEGER PRIMARY KEY,channel_influence_id TEXT,channel_type TEXT,name TEXT);");
                p0.execSQL("CREATE TABLE in_app_message (_id INTEGER PRIMARY KEY,display_quantity INTEGER,last_display INTEGER,message_id TEXT,displayed_in_session INTEGER,click_ids TEXT);");
                if (0 < OneSignalDbHelper.SQL_INDEX_ENTRIES.length) {
                    p0.execSQL(OneSignalDbHelper.SQL_INDEX_ENTRIES[0]);
                    // loop back -> :goto_1b
                }
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    public void onDowngrade(android.database.sqlite.SQLiteDatabase p0, int p1, int p2) {
        OneSignal.Log(OneSignal$LOG_LEVEL.WARN, "SDK version rolled back! Clearing OneSignal.db as it could be in an unexpected state.");
        synchronized (OneSignalDbHelper.LOCK) {
            try {
                Cursor p2 = p0.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", 0);
            }
            try {
                int v1 = p2.getCount();
                ArrayList v0 = new ArrayList(v1);
                boolean v1 = p2.moveToNext();
                if (v1 != 0) {
                    String v1 = p2.getString(0);
                    v0.add(v1);
                    // loop back -> :goto_1a
                }
                Iterator v0 = v0.iterator();
                boolean v1 = v0.hasNext();
                if (v1 != 0) {
                    Object v1 = v0.next();
                    boolean v2 = ((String) v1).startsWith("sqlite_");
                    if (v2 != 0) {
                        // loop back -> :goto_2d
                    }
                    StringBuilder v2 = new StringBuilder();
                    v2.append("DROP TABLE IF EXISTS ");
                    v2.append(((String) v1));
                    String v1 = v2.toString();
                    p0.execSQL(v1);
                }
                // loop back -> :goto_2d
            }
            try {
                p2.close();
                this.onCreate(p0);
            }
            return;
            catch (Throwable e) {
                p2.close();
                throw e;
                catch (Throwable e) {
                    catch (Throwable e) {
                    }
                }
                throw e;
            }
        }
    }

    public void onUpgrade(android.database.sqlite.SQLiteDatabase p0, int p1, int p2) {
        StringBuilder v1 = new StringBuilder();
        v1.append("OneSignal Database onUpgrade from: ");
        v1.append(p1);
        v1.append(" to: ");
        v1.append(p2);
        String p2 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, p2);
        synchronized (OneSignalDbHelper.LOCK) {
            try {
                this.internalOnUpgrade(p0, p1);
            }
            catch (Throwable e) {
                catch (Throwable e) {
                    catch (SQLiteException e) {
                        try {
                            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Error in upgrade, migration may have already run! Skipping!", e);
                        }
                        return;
                    }
                }
                throw e;
            }
        }
    }

    public android.database.Cursor query(String p0, String[] p1, String p2, String[] p3, String p4, String p5, String p6) {
        synchronized (OneSignalDbHelper.LOCK) {
            try {
                SQLiteDatabase v2 = this.getSQLiteDatabaseWithRetries();
                Cursor v0 = v2.query(p0, p1, p2, p3, p4, p5, p6);
            }
            return v0;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    public android.database.Cursor query(String p0, String[] p1, String p2, String[] p3, String p4, String p5, String p6, String p7) {
        synchronized (OneSignalDbHelper.LOCK) {
            try {
                SQLiteDatabase v2 = this.getSQLiteDatabaseWithRetries();
                Cursor v0 = v2.query(p0, p1, p2, p3, p4, p5, p6, p7);
            }
            return v0;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    void setOutcomeTableProvider(com.onesignal.outcomes.data.OSOutcomeTableProvider p0) {
        OneSignalDbHelper.outcomeTableProvider = p0;
    }

    public int update(String p0, android.content.ContentValues p1, String p2, String[] p3) {
        if (p1 != 0) {
            String v1 = p1.toString();
            boolean v1 = v1.isEmpty();
            if (v1 != 0) {
            } else {
                synchronized (OneSignalDbHelper.LOCK) {
                    try {
                        SQLiteDatabase v2 = this.getSQLiteDatabaseWithRetries();
                    }
                    try {
                        v2.beginTransaction();
                        int v0 = v2.update(p0, p1, p2, p3);
                        v2.setTransactionSuccessful();
                    }
                    try {
                        v2.endTransaction();
                    }
                    catch (SQLiteException e) {
                        try {
                            OneSignalDbHelper.logger.error("Error closing transaction! ", e);
                            catch (IllegalStateException e) {
                                OneSignalDbHelper.logger.error("Error closing transaction! ", e);
                            }
                            catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (IllegalStateException e) {
                                try {
                                StringBuilder v4 = new StringBuilder();
                                v4.append("Error under update transaction under table: ");
                                v4.append(e);
                                v4.append(" with whereClause: ");
                                v4.append("Error closing transaction! ");
                                v4.append(" and whereArgs: ");
                                v4.append(p3);
                                String p0 = v4.toString();
                                OneSignalDbHelper.logger.error(p0, e);
                                }
                                if (v2 == 0) { /* -> :cond_ae */ }
                                try {
                                v2.endTransaction();
                                }
                                catch (SQLiteException e) {
                                try {
                                // loop back -> :goto_2a
                                catch (IllegalStateException e) {
                                }
                                // loop back -> :goto_34
                                catch (SQLiteException e) {
                                try {
                                StringBuilder v4 = new StringBuilder();
                                v4.append("Error updating on table: ");
                                v4.append(e);
                                v4.append(" with whereClause: ");
                                v4.append("Error closing transaction! ");
                                v4.append(" and whereArgs: ");
                                v4.append(p3);
                                String p0 = v4.toString();
                                OneSignalDbHelper.logger.error(p0, e);
                                }
                                if (v2 == 0) { /* -> :cond_ae */ }
                                try {
                                v2.endTransaction();
                                }
                                catch (SQLiteException e) {
                                try {
                                // loop back -> :goto_2a
                                catch (IllegalStateException e) {
                                // loop back -> :goto_34
                                }
                                }
                                return v0;
                                if (v2 == 0) { /* -> :cond_c7 */ }
                                try {
                                v2.endTransaction();
                                }
                                catch (SQLiteException e) {
                                try {
                                OneSignalDbHelper.logger.error("Error closing transaction! ", e);
                                catch (IllegalStateException e) {
                                OneSignalDbHelper.logger.error("Error closing transaction! ", e);
                                throw e;
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                }
                                }
                                throw e;
                                return v0;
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
                        }
                    }
                }
            }
        }
    }

}