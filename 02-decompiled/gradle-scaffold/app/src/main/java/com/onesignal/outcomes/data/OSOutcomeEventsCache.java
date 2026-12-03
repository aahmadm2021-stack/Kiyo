package com.onesignal.outcomes.data;

import android.content.ContentValues;
import android.database.Cursor;
import com.onesignal.OSLogger;
import com.onesignal.OSSharedPreferences;
import com.onesignal.OneSignalDb;
import com.onesignal.influence.domain.OSInfluence;
import com.onesignal.influence.domain.OSInfluenceChannel;
import com.onesignal.influence.domain.OSInfluenceType;
import com.onesignal.outcomes.domain.OSCachedUniqueOutcome;
import com.onesignal.outcomes.domain.OSOutcomeEventParams;
import com.onesignal.outcomes.domain.OSOutcomeSource;
import com.onesignal.outcomes.domain.OSOutcomeSourceBody;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.jvm.internal.t;
import org.json.JSONArray;

// Source file: SourceFile
public final class OSOutcomeEventsCache {
    private final com.onesignal.OneSignalDb dbHelper;
    private final com.onesignal.OSLogger logger;
    private final com.onesignal.OSSharedPreferences preferences;

    public OSOutcomeEventsCache(com.onesignal.OSLogger p0, com.onesignal.OneSignalDb p1, com.onesignal.OSSharedPreferences p2) {
        t.f(p0, "logger");
        t.f(p1, "dbHelper");
        t.f(p2, "preferences");
        super();
        this.logger = p0;
        this.dbHelper = p1;
        this.preferences = p2;
    }

    // Signature: (Ljava/util/List<Lcom/onesignal/outcomes/domain/OSCachedUniqueOutcome;>;Lorg/json/JSONArray;Lcom/onesignal/influence/domain/OSInfluenceChannel;)V
    private final void addIdToListFromChannel(java.util.List p0, org.json.JSONArray p1, com.onesignal.influence.domain.OSInfluenceChannel p2) {
        if (p1 != 0) {
            int v0 = p1.length();
            if (0 < v0) {
                try {
                    String v2 = p1.getString(0);
                    t.e(v2, "influenceId");
                    OSCachedUniqueOutcome v3 = new OSCachedUniqueOutcome(v2, p2);
                    p0.add(v3);
                }
                catch (JSONException e) {
                    e.printStackTrace();
                    // loop back -> :goto_7
                }
            }
        }
    }

    // Signature: (Ljava/util/List<Lcom/onesignal/outcomes/domain/OSCachedUniqueOutcome;>;Lcom/onesignal/outcomes/domain/OSOutcomeSourceBody;)V
    private final void addIdsToListFromSource(java.util.List p0, com.onesignal.outcomes.domain.OSOutcomeSourceBody p1) {
        if (p1 != 0) {
            JSONArray v0 = p1.getInAppMessagesIds();
            JSONArray p1 = p1.getNotificationIds();
            this.addIdToListFromChannel(p0, v0, OSInfluenceChannel.IAM);
            this.addIdToListFromChannel(p0, p1, OSInfluenceChannel.NOTIFICATION);
        }
    }

    private final com.onesignal.outcomes.domain.OSOutcomeSource getIAMInfluenceSource(com.onesignal.influence.domain.OSInfluenceType p0, com.onesignal.outcomes.domain.OSOutcomeSourceBody p1, com.onesignal.outcomes.domain.OSOutcomeSourceBody p2, String p3, com.onesignal.outcomes.domain.OSOutcomeSource p4) {
        int p0 = p0.ordinal();
        if (OSOutcomeEventsCache$WhenMappings.$EnumSwitchMapping$1[p0] != 1) {
            if (OSOutcomeEventsCache$WhenMappings.$EnumSwitchMapping$1[p0] != 2) {
            } else {
                JSONArray p0 = new JSONArray(p3);
                p2.setInAppMessagesIds(p0);
                if (p4 != 0) {
                    OSOutcomeSource p4 = p4.setIndirectBody(p2);
                    if (p4 != 0) {
                    } else {
                        OSOutcomeSource p4 = new OSOutcomeSource(0, p2);
                        JSONArray p0 = new JSONArray(p3);
                        2.setInAppMessagesIds(p0);
                        if (p4 != 0) {
                            OSOutcomeSource p4 = p4.setDirectBody(2);
                            if (p4 != 0) {
                            } else {
                                OSOutcomeSource p4 = new OSOutcomeSource(2, 0);
                            }
                            return p4;
                        }
                    }
                }
            }
        }
    }

    private final com.onesignal.outcomes.domain.OSOutcomeSource getNotificationInfluenceSource(com.onesignal.influence.domain.OSInfluenceType p0, com.onesignal.outcomes.domain.OSOutcomeSourceBody p1, com.onesignal.outcomes.domain.OSOutcomeSourceBody p2, String p3) {
        int p0 = p0.ordinal();
        if (OSOutcomeEventsCache$WhenMappings.$EnumSwitchMapping$0[p0] != 1) {
            if (OSOutcomeEventsCache$WhenMappings.$EnumSwitchMapping$0[p0] != 2) {
            } else {
                JSONArray p0 = new JSONArray(p3);
                p2.setNotificationIds(p0);
                OSOutcomeSource p0 = new OSOutcomeSource(0, p2);
                JSONArray p0 = new JSONArray(p3);
                2.setNotificationIds(p0);
                OSOutcomeSource p0 = new OSOutcomeSource(2, 0);
            }
            return p0;
        }
    }

    public final void cleanCachedUniqueOutcomeEventNotifications(String p0, String p1) {
        synchronized (this) {
            try {
                t.f(p0, "notificationTableName");
                t.f(p1, "notificationIdColumnName");
                StringBuilder v0 = new StringBuilder();
                v0.append("NOT EXISTS(SELECT NULL FROM ");
                v0.append(p0);
                v0.append(" n ");
                v0.append("WHERE");
                v0.append(" n.");
                v0.append(p1);
                v0.append(" = ");
                v0.append("channel_influence_id");
                v0.append(" AND ");
                v0.append("channel_type");
                v0.append(" = \"");
                String p0 = OSInfluenceChannel.NOTIFICATION.toString();
                t.e(Locale.ROOT, "Locale.ROOT");
                if (p0 != 0) {
                    String p0 = p0.toLowerCase(Locale.ROOT);
                    t.e(p0, "(this as java.lang.String).toLowerCase(locale)");
                    v0.append(p0);
                    v0.append("\")");
                    String p0 = v0.toString();
                    this.dbHelper.delete("cached_unique_outcome", p0, 0);
                }
                return;
            }
            try {
                NullPointerException p0 = new NullPointerException("null cannot be cast to non-null type java.lang.String");
                throw p0;
            }
            catch (Throwable e) {
                catch (Throwable e) {
                }
                throw e;
            }
        }
    }

    public final void deleteOldOutcomeEvent(com.onesignal.outcomes.domain.OSOutcomeEventParams p0) {
        synchronized (this) {
            try {
                t.f(p0, "event");
                long v4 = p0.getTimestamp();
                String p0 = String.valueOf(v4, v5);
                new String[][1][0] = p0;
                this.dbHelper.delete("outcome", "timestamp = ?", new String[][1]);
            }
        }
        return;
        catch (Throwable e) {
        }
        throw e;
    }

    // Signature: ()Ljava/util/List<Lcom/onesignal/outcomes/domain/OSOutcomeEventParams;>;
    public final java.util.List getAllEventsToSend() {
        synchronized (this) {
            try {
                ArrayList v8 = new ArrayList();
            }
            try {
                Cursor v10 = this.dbHelper.query("outcome", 0, 0, 0, 0, 0, 0);
            }
            try {
                boolean v0 = v10.moveToFirst();
                if (v0 != 0) {
                    int v0 = v10.getColumnIndex("notification_influence_type");
                    String v0 = v10.getString(v0);
                    OSInfluenceType v0 = OSInfluenceType.Companion.fromString(v0);
                    int v2 = v10.getColumnIndex("iam_influence_type");
                    String v2 = v10.getString(v2);
                    OSInfluenceType v2 = OSInfluenceType.Companion.fromString(v2);
                    int v1 = v10.getColumnIndex("notification_ids");
                    String v1 = v10.getString(v1);
                    if (v1 != 0) {
                    } else {
                    }
                    int v3 = v10.getColumnIndex("iam_ids");
                    String v3 = v10.getString(v3);
                    if (v3 != 0) {
                    } else {
                    }
                    int v3 = v10.getColumnIndex("name");
                    String v12 = v10.getString(v3);
                    int v3 = v10.getColumnIndex("weight");
                    float v14 = v10.getFloat(v3);
                    int v3 = v10.getColumnIndex("timestamp");
                    long v15 = v10.getLong(v3);
                }
                try {
                    OSOutcomeSourceBody v3 = new OSOutcomeSourceBody(0, 0, 3, 0);
                    OSOutcomeSourceBody v6 = new OSOutcomeSourceBody(0, 0, 3, 0);
                    OSOutcomeSource v0 = this.getNotificationInfluenceSource(v0, v3, v6, "[]");
                    this.getIAMInfluenceSource(v2, v3, v6, "[]", v0);
                    if (v0 != 0) {
                    } else {
                        OSOutcomeSource v0 = new OSOutcomeSource(0, 0);
                        // loop back -> :goto_92
                    }
                    t.e(v12, "name");
                    new OSOutcomeEventParams().<init>(v12, v0, v14, v15, 0);
                    v8.add(new OSOutcomeEventParams());
                }
                catch (JSONException e) {
                    try {
                        this.logger.error("Generating JSONArray from notifications ids outcome:JSON Failed.", e);
                        boolean v0 = v10.moveToNext();
                    }
                    if (v0 != 0) { /* -> :cond_1f */ }
                    try {
                        boolean v0 = v10.isClosed();
                        if (v0 == 0) {
                            v10.close();
                        }
                    }
                }
                return v8;
                catch (Throwable e) {
                    catch (Throwable e) {
                        catch (Throwable e) {
                            catch (Throwable e) {
                                if (v10 != 0) {
                                try {
                                boolean v1 = v10.isClosed();
                                if (v1 == 0) {
                                v10.close();
                                }
                                }
                                throw e;
                                }
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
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

    // Signature: (Ljava/lang/String;Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;)Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;
    public final java.util.List getNotCachedUniqueInfluencesForOutcome(String p0, java.util.List p1) {
        synchronized (this) {
            try {
                t.f(p0, "name");
                t.f(p1, "influences");
                ArrayList v2 = new ArrayList();
            }
            try {
                Iterator v3 = p1.iterator();
                boolean v5 = v3.hasNext();
                if (v5 != 0) {
                    Object v5 = v3.next();
                    JSONArray v6 = new JSONArray();
                    JSONArray v7 = ((OSInfluence) v5).getIds();
                    if (v7 == 0) { /* -> :cond_1b */ }
                    int v8 = v7.length();
                    if (0 < v8) {
                        String v11 = v7.getString(0);
                        OSInfluenceChannel v12 = ((OSInfluence) v5).getInfluenceChannel();
                        new String[][3][0] = v11;
                        String v12 = v12.toString();
                        new String[][3][1] = v12;
                        new String[][3][2] = p0;
                        Cursor v4 = this.dbHelper.query("cached_unique_outcome", new String[][0], "channel_influence_id = ? AND channel_type = ? AND name = ?", new String[][3], 0, 0, 0, "1");
                        t.e(v4, "cursor");
                        int v12 = v4.getCount();
                        if (v12 == 0) {
                            v6.put(v11);
                        }
                        // loop back -> :goto_38
                    }
                    int v7 = v6.length();
                    if (v7 <= 0) { /* -> :cond_1b */ }
                    OSInfluence v5 = ((OSInfluence) v5).copy();
                    v5.setIds(v6);
                    v2.add(v5);
                }
                // loop back -> :goto_1b
            }
            if (v4 != 0) {
                try {
                    boolean v0 = v4.isClosed();
                    if (v0 == 0) {
                        v4.close();
                    }
                    catch (Throwable e) {
                        catch (Throwable e) {
                            catch (JSONException e) {
                                try {
                                e.printStackTrace();
                                }
                                if (v4 != 0) {
                                try {
                                boolean v0 = v4.isClosed();
                                }
                                if (v0 == 0) {
                                // loop back -> :goto_92
                                }
                                }
                            }
                            return v2;
                            if (v4 != 0) {
                                try {
                                boolean v2 = v4.isClosed();
                                if (v2 == 0) {
                                v4.close();
                                }
                                }
                                throw v0;
                            }
                            catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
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

    // Signature: ()Ljava/util/Set<Ljava/lang/String;>;
    public final java.util.Set getUnattributedUniqueOutcomeEventsSentByChannel() {
        String v1 = this.preferences.getPreferencesName();
        Set v0 = this.preferences.getStringSet(v1, "PREFS_OS_UNATTRIBUTED_UNIQUE_OUTCOME_EVENTS_SENT", 0);
        return v0;
    }

    public final boolean isOutcomesV2ServiceEnabled() {
        String v1 = this.preferences.getPreferencesName();
        String v2 = this.preferences.getOutcomesV2KeyName();
        boolean v0 = this.preferences.getBool(v1, v2, 0);
        return v0;
    }

    public final void saveOutcomeEvent(com.onesignal.outcomes.domain.OSOutcomeEventParams p0) {
        synchronized (this) {
            try {
                t.f(p0, "eventParams");
                JSONArray v0 = new JSONArray();
                JSONArray v1 = new JSONArray();
                OSOutcomeSource v3 = p0.getOutcomeSource();
                if (v3 != 0) {
                    OSOutcomeSourceBody v3 = v3.getDirectBody();
                    if (v3 != 0) {
                        JSONArray v4 = v3.getNotificationIds();
                        if (v4 != 0) {
                            int v5 = v4.length();
                            if (v5 > 0) {
                            } else {
                            }
                            JSONArray v3 = v3.getInAppMessagesIds();
                            if (v3 != 0) {
                                int v5 = v3.length();
                                if (v5 > 0) {
                                }
                            }
                            OSOutcomeSource v4 = p0.getOutcomeSource();
                            if (v4 != 0) {
                                OSOutcomeSourceBody v4 = v4.getIndirectBody();
                                if (v4 != 0) {
                                JSONArray v5 = v4.getNotificationIds();
                                if (v5 != 0) {
                                int v6 = v5.length();
                                if (v6 > 0) {
                                }
                                }
                                JSONArray v4 = v4.getInAppMessagesIds();
                                if (v4 != 0) {
                                int v5 = v4.length();
                                if (v5 > 0) {
                                }
                                }
                                }
                            }
                            ContentValues v4 = new ContentValues();
                            String v0 = v5.toString();
                            v4.put("notification_ids", v0);
                            String v1 = v4.toString();
                            v4.put("iam_ids", v1);
                            String v1 = OSInfluenceType.INDIRECT.toString();
                            if (v1 != 0) {
                                String v1 = v1.toLowerCase();
                                t.e(v1, "(this as java.lang.String).toLowerCase()");
                                v4.put("notification_influence_type", v1);
                                String v1 = OSInfluenceType.INDIRECT.toString();
                                if (v1 != 0) {
                                String v1 = v1.toLowerCase();
                                t.e(v1, "(this as java.lang.String).toLowerCase()");
                                v4.put("iam_influence_type", v1);
                                String v1 = p0.getOutcomeId();
                                v4.put("name", v1);
                                float v1 = p0.getWeight();
                                Float v1 = Float.valueOf(v1);
                                v4.put("weight", v1);
                                long v1 = p0.getTimestamp();
                                Long p0 = Long.valueOf(v1, "(this as java.lang.String).toLowerCase()");
                                v4.put("timestamp", p0);
                                this.dbHelper.insert("outcome", 0, v4);
                                }
                                return;
                            }
                            try {
                                NullPointerException p0 = new NullPointerException("null cannot be cast to non-null type java.lang.String");
                                throw p0;
                            }
                            NullPointerException p0 = new NullPointerException("null cannot be cast to non-null type java.lang.String");
                            throw p0;
                        }
                        catch (Throwable e) {
                            catch (Throwable e) {
                            }
                            throw e;
                        }
                    }
                }
            }
        }
    }

    // Signature: (Ljava/util/Set<Ljava/lang/String;>;)V
    public final void saveUnattributedUniqueOutcomeEventsSentByChannel(java.util.Set p0) {
        String v1 = this.preferences.getPreferencesName();
        t.c(p0);
        this.preferences.saveStringSet(v1, "PREFS_OS_UNATTRIBUTED_UNIQUE_OUTCOME_EVENTS_SENT", p0);
    }

    public final void saveUniqueOutcomeEventParams(com.onesignal.outcomes.domain.OSOutcomeEventParams p0) {
        synchronized (this) {
            try {
                t.f(p0, "eventParams");
                StringBuilder v1 = new StringBuilder();
                v1.append("OneSignal saveUniqueOutcomeEventParams: ");
                v1.append(p0);
                String v1 = v1.toString();
                this.logger.debug(v1);
                String v0 = p0.getOutcomeId();
                ArrayList v1 = new ArrayList();
                OSOutcomeSource v2 = p0.getOutcomeSource();
                if (v2 != 0) {
                    OSOutcomeSourceBody v2 = v2.getDirectBody();
                } else {
                }
                OSOutcomeSource p0 = p0.getOutcomeSource();
                if (p0 != 0) {
                    OSOutcomeSourceBody p0 = p0.getIndirectBody();
                } else {
                }
                this.addIdsToListFromSource(v1, 0);
                this.addIdsToListFromSource(v1, 0);
                Iterator p0 = v1.iterator();
                boolean v1 = p0.hasNext();
                if (v1 != 0) {
                    Object v1 = p0.next();
                    ContentValues v2 = new ContentValues();
                    String v5 = ((OSCachedUniqueOutcome) v1).getInfluenceId();
                    v2.put("channel_influence_id", v5);
                    OSInfluenceChannel v1 = ((OSCachedUniqueOutcome) v1).getChannel();
                    String v1 = v1.toString();
                    v2.put("channel_type", v1);
                    v2.put("name", v0);
                    this.dbHelper.insert("cached_unique_outcome", 0, v2);
                }
                // loop back -> :goto_48
            }
        }
        return;
        catch (Throwable e) {
        }
        throw e;
    }

    // === Inner / Anonymous Class: OSOutcomeEventsCache$WhenMappings ===
    // Source file: SourceFile
    public final class OSOutcomeEventsCache$WhenMappings {
        public static final int[] $EnumSwitchMapping$0;
        public static final int[] $EnumSwitchMapping$1;

        static {
            OSInfluenceType[] v0 = OSInfluenceType.values();
            OSOutcomeEventsCache$WhenMappings.$EnumSwitchMapping$0 = new int[][v0.length];
            int v2 = OSInfluenceType.DIRECT.ordinal();
            new int[][v0.length][v2] = 1;
            int v4 = OSInfluenceType.INDIRECT.ordinal();
            new int[][v0.length][v4] = 2;
            OSInfluenceType[] v0 = OSInfluenceType.values();
            OSOutcomeEventsCache$WhenMappings.$EnumSwitchMapping$1 = new int[][v0.length];
            int v1 = OSInfluenceType.DIRECT.ordinal();
            new int[][v0.length][v1] = 1;
            int v1 = OSInfluenceType.INDIRECT.ordinal();
            new int[][v0.length][v1] = 2;
        }

    }
}
