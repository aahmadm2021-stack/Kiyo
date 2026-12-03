package com.onesignal.influence.data;

import com.onesignal.influence.OSInfluenceConstants;
import com.onesignal.influence.domain.OSInfluence;
import com.onesignal.influence.domain.OSInfluenceChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.s;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class OSTrackerFactory {
    private final com.onesignal.influence.data.OSInfluenceDataRepository dataRepository;
    private final java.util.concurrent.ConcurrentHashMap trackers;

    public OSTrackerFactory(com.onesignal.OSSharedPreferences p0, com.onesignal.OSLogger p1, com.onesignal.OSTime p2) {
        t.f(p0, "preferences");
        t.f(p1, "logger");
        t.f(p2, "timeProvider");
        super();
        ConcurrentHashMap v0 = new ConcurrentHashMap();
        this.trackers = v0;
        OSInfluenceDataRepository v1 = new OSInfluenceDataRepository(p0);
        this.dataRepository = v1;
        String v2 = OSInfluenceConstants.INSTANCE.getIAM_TAG();
        OSInAppMessageTracker v3 = new OSInAppMessageTracker(v1, p1, p2);
        v0.put(v2, v3);
        String p0 = OSInfluenceConstants.INSTANCE.getNOTIFICATION_TAG();
        OSNotificationTracker v2 = new OSNotificationTracker(v1, p1, p2);
        v0.put(p0, v2);
    }

    // Signature: (Lorg/json/JSONObject;Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;)V
    public final void addSessionData(org.json.JSONObject p0, java.util.List p1) {
        t.f(p0, "jsonObject");
        t.f(p1, "influences");
        Iterator p1 = ((Iterable) p1).iterator();
        boolean v0 = p1.hasNext();
        if (v0 != 0) {
            Object v0 = p1.next();
            OSInfluenceChannel v1 = ((OSInfluence) v0).getInfluenceChannel();
            int v1 = v1.ordinal();
            if (OSTrackerFactory$WhenMappings.$EnumSwitchMapping$0[v1] != 1) {
                // loop back -> :goto_10
            }
            OSChannelTracker v1 = this.getNotificationChannelTracker();
            v1.addSessionData(p0, ((OSInfluence) v0));
            // loop back -> :goto_10
        }
    }

    public final com.onesignal.influence.data.OSChannelTracker getChannelByEntryAction(com.onesignal.OneSignal$AppEntryAction p0) {
        t.f(p0, "entryAction");
        boolean p0 = p0.isNotificationClick();
        if (p0 != 0) {
            OSChannelTracker p0 = this.getNotificationChannelTracker();
        } else {
        }
        return 0;
    }

    // Signature: ()Ljava/util/List<Lcom/onesignal/influence/data/OSChannelTracker;>;
    public final java.util.List getChannels() {
        ArrayList v0 = new ArrayList();
        OSChannelTracker v1 = this.getNotificationChannelTracker();
        v0.add(v1);
        OSChannelTracker v1 = this.getIAMChannelTracker();
        v0.add(v1);
        return v0;
    }

    // Signature: (Lcom/onesignal/OneSignal$AppEntryAction;)Ljava/util/List<Lcom/onesignal/influence/data/OSChannelTracker;>;
    public final java.util.List getChannelsToResetByEntryAction(com.onesignal.OneSignal$AppEntryAction p0) {
        t.f(p0, "entryAction");
        ArrayList v0 = new ArrayList();
        boolean v1 = p0.isAppClose();
        if (v1 != 0) {
            return v0;
        }
        boolean p0 = p0.isAppOpen();
        if (p0 != 0) {
            OSChannelTracker p0 = this.getNotificationChannelTracker();
        } else {
        }
        if (0 != 0) {
            v0.add(0);
        }
        OSChannelTracker p0 = this.getIAMChannelTracker();
        v0.add(p0);
        return v0;
    }

    public final com.onesignal.influence.data.OSChannelTracker getIAMChannelTracker() {
        String v1 = OSInfluenceConstants.INSTANCE.getIAM_TAG();
        Object v0 = this.trackers.get(v1);
        t.c(v0);
        return ((OSChannelTracker) v0);
    }

    // Signature: ()Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;
    public final java.util.List getInfluences() {
        Collection v0 = this.trackers.values();
        t.e(v0, "trackers.values");
        int v2 = s.t(((Iterable) v0), 10);
        ArrayList v1 = new ArrayList(v2);
        Iterator v0 = ((Iterable) v0).iterator();
        boolean v2 = v0.hasNext();
        if (v2 != 0) {
            Object v2 = v0.next();
            OSInfluence v2 = ((OSChannelTracker) v2).getCurrentSessionInfluence();
            v1.add(v2);
            // loop back -> :goto_1c
        }
        return v1;
    }

    public final com.onesignal.influence.data.OSChannelTracker getNotificationChannelTracker() {
        String v1 = OSInfluenceConstants.INSTANCE.getNOTIFICATION_TAG();
        Object v0 = this.trackers.get(v1);
        t.c(v0);
        return ((OSChannelTracker) v0);
    }

    // Signature: ()Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;
    public final java.util.List getSessionInfluences() {
        Collection v0 = this.trackers.values();
        t.e(v0, "trackers.values");
        ArrayList v1 = new ArrayList();
        Iterator v0 = ((Iterable) v0).iterator();
        boolean v2 = v0.hasNext();
        if (v2 != 0) {
            Object v2 = v0.next();
            String v3 = ((OSChannelTracker) v2).getIdTag();
            String v4 = OSInfluenceConstants.INSTANCE.getIAM_TAG();
            boolean v3 = t.a(v3, v4);
            if ((v3 ^ 1) == 0) { /* -> :cond_16 */ }
            v1.add(v2);
            // loop back -> :goto_16
        }
        int v2 = s.t(v1, 10);
        ArrayList v0 = new ArrayList(v2);
        Iterator v1 = v1.iterator();
        boolean v2 = v1.hasNext();
        if (v2 != 0) {
            Object v2 = v1.next();
            OSInfluence v2 = ((OSChannelTracker) v2).getCurrentSessionInfluence();
            v0.add(v2);
            // loop back -> :goto_48
        }
        return v0;
    }

    public final void initFromCache() {
        Collection v0 = this.trackers.values();
        t.e(v0, "trackers.values");
        Iterator v0 = ((Iterable) v0).iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            ((OSChannelTracker) v1).initInfluencedTypeFromCache();
            // loop back -> :goto_11
        }
    }

    public final void saveInfluenceParams(com.onesignal.OneSignalRemoteParams$InfluenceParams p0) {
        t.f(p0, "influenceParams");
        this.dataRepository.saveInfluenceParams(p0);
    }

    // === Inner / Anonymous Class: OSTrackerFactory$WhenMappings ===
    // Source file: SourceFile
    public final class OSTrackerFactory$WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            OSInfluenceChannel[] v0 = OSInfluenceChannel.values();
            OSTrackerFactory$WhenMappings.$EnumSwitchMapping$0 = new int[][v0.length];
            int v1 = OSInfluenceChannel.NOTIFICATION.ordinal();
            new int[][v0.length][v1] = 1;
            int v1 = OSInfluenceChannel.IAM.ordinal();
            new int[][v0.length][v1] = 2;
        }

    }
}
