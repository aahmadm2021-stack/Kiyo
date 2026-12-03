package com.onesignal.outcomes.data;

import android.database.sqlite.SQLiteDatabase;
import com.onesignal.influence.domain.OSInfluenceChannel;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class OSOutcomeTableProvider {
    public OSOutcomeTableProvider() {
        super();
    }

    public final void upgradeCacheOutcomeTableRevision1To2(android.database.sqlite.SQLiteDatabase p0) {
        t.f(p0, "db");
        StringBuilder v1 = new StringBuilder();
        v1.append("_id,name");
        v1.append(",");
        v1.append("notification_id");
        String v1 = v1.toString();
        StringBuilder v4 = new StringBuilder();
        v4.append("_id,name");
        v4.append(",");
        v4.append("channel_influence_id");
        String v2 = v4.toString();
        try {
            p0.execSQL("BEGIN TRANSACTION;");
            p0.execSQL("CREATE TABLE cached_unique_outcome (_id INTEGER PRIMARY KEY,channel_influence_id TEXT,channel_type TEXT,name TEXT);");
            StringBuilder v4 = new StringBuilder();
            v4.append("INSERT INTO cached_unique_outcome(");
            v4.append(v2);
            v4.append(")");
            v4.append(" SELECT ");
            v4.append(v1);
            v4.append(" FROM ");
            v4.append("cached_unique_outcome_notification");
            v4.append(";");
            String v1 = v4.toString();
            p0.execSQL(v1);
            StringBuilder v1 = new StringBuilder();
            v1.append("UPDATE cached_unique_outcome SET channel_type = '");
            String v2 = OSInfluenceChannel.NOTIFICATION.toString();
            v1.append(v2);
            v1.append("';");
            String v1 = v1.toString();
            p0.execSQL(v1);
            StringBuilder v1 = new StringBuilder();
            v1.append("DROP TABLE ");
            v1.append("cached_unique_outcome_notification");
            v1.append(59);
            String v1 = v1.toString();
            p0.execSQL(v1);
        }
        catch (Throwable e) {
            catch (Throwable e) {
                catch (SQLiteException e) {
                    try {
                        e.printStackTrace();
                    }
                    p0.execSQL("COMMIT;");
                    return;
                    p0.execSQL("COMMIT;");
                    throw e;
                }
            }
        }
    }

    public final void upgradeOutcomeTableRevision1To2(android.database.sqlite.SQLiteDatabase p0) {
        t.f(p0, "db");
        try {
            p0.execSQL("BEGIN TRANSACTION;");
            StringBuilder v2 = new StringBuilder();
            v2.append("CREATE TEMPORARY TABLE outcome_backup(");
            v2.append("_id,session,notification_ids,name,timestamp");
            v2.append(");");
            String v2 = v2.toString();
            p0.execSQL(v2);
            StringBuilder v2 = new StringBuilder();
            v2.append("INSERT INTO outcome_backup SELECT ");
            v2.append("_id,session,notification_ids,name,timestamp");
            v2.append(" FROM outcome;");
            String v2 = v2.toString();
            p0.execSQL(v2);
            p0.execSQL("DROP TABLE outcome;");
            p0.execSQL("CREATE TABLE outcome (_id INTEGER PRIMARY KEY,session TEXT,notification_ids TEXT,name TEXT,timestamp TIMESTAMP,weight FLOAT);");
            StringBuilder v2 = new StringBuilder();
            v2.append("INSERT INTO outcome (");
            v2.append("_id,session,notification_ids,name,timestamp");
            v2.append(", weight) SELECT ");
            v2.append("_id,session,notification_ids,name,timestamp");
            v2.append(", 0 FROM outcome_backup;");
            String v1 = v2.toString();
            p0.execSQL(v1);
            p0.execSQL("DROP TABLE outcome_backup;");
        }
        catch (Throwable e) {
            catch (Throwable e) {
                catch (SQLiteException e) {
                    try {
                        e.printStackTrace();
                    }
                    p0.execSQL("COMMIT;");
                    return;
                    p0.execSQL("COMMIT;");
                    throw e;
                }
            }
        }
    }

    public final void upgradeOutcomeTableRevision2To3(android.database.sqlite.SQLiteDatabase p0) {
        t.f(p0, "db");
        StringBuilder v2 = new StringBuilder();
        v2.append("_id,name,timestamp,notification_ids,weight");
        v2.append(",");
        v2.append("session");
        String v2 = v2.toString();
        StringBuilder v5 = new StringBuilder();
        v5.append("_id,name,timestamp,notification_ids,weight");
        v5.append(",");
        v5.append("notification_influence_type");
        String v3 = v5.toString();
        try {
            p0.execSQL("BEGIN TRANSACTION;");
            StringBuilder v5 = new StringBuilder();
            v5.append("ALTER TABLE outcome RENAME TO ");
            v5.append("outcome_aux");
            v5.append(";");
            String v5 = v5.toString();
            p0.execSQL(v5);
            p0.execSQL("CREATE TABLE outcome (_id INTEGER PRIMARY KEY,notification_influence_type TEXT,iam_influence_type TEXT,notification_ids TEXT,iam_ids TEXT,name TEXT,timestamp TIMESTAMP,weight FLOAT);");
            StringBuilder v5 = new StringBuilder();
            v5.append("INSERT INTO outcome(");
            v5.append(v3);
            v5.append(")");
            v5.append(" SELECT ");
            v5.append(v2);
            v5.append(" FROM ");
            v5.append("outcome_aux");
            v5.append(";");
            String v0 = v5.toString();
            p0.execSQL(v0);
            StringBuilder v0 = new StringBuilder();
            v0.append("DROP TABLE ");
            v0.append("outcome_aux");
            v0.append(59);
            String v0 = v0.toString();
            p0.execSQL(v0);
        }
        catch (Throwable e) {
            catch (Throwable e) {
                catch (SQLiteException e) {
                    try {
                        e.printStackTrace();
                    }
                    p0.execSQL("COMMIT;");
                    return;
                    p0.execSQL("COMMIT;");
                    throw e;
                }
            }
        }
    }

}