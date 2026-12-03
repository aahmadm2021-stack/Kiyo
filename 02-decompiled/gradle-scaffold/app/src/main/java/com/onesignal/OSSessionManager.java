package com.onesignal;

import com.onesignal.influence.data.OSChannelTracker;
import com.onesignal.influence.data.OSTrackerFactory;
import com.onesignal.influence.domain.OSInfluence;
import com.onesignal.influence.domain.OSInfluenceType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

// Source file: SourceFile
public class OSSessionManager {
    private static final String OS_END_CURRENT_SESSION;
    private com.onesignal.OSLogger logger;
    private com.onesignal.OSSessionManager$SessionListener sessionListener;
    protected com.onesignal.influence.data.OSTrackerFactory trackerFactory;

    public OSSessionManager(com.onesignal.OSSessionManager$SessionListener p0, com.onesignal.influence.data.OSTrackerFactory p1, com.onesignal.OSLogger p2) {
        super();
        this.sessionListener = p0;
        this.trackerFactory = p1;
        this.logger = p2;
    }

    static com.onesignal.OSSessionManager$SessionListener access$000(com.onesignal.OSSessionManager p0) {
        return p0.sessionListener;
    }

    private void attemptSessionUpgrade(com.onesignal.OneSignal$AppEntryAction p0, String p1) {
        StringBuilder v1 = new StringBuilder();
        v1.append("OneSignal SessionManager attemptSessionUpgrade with entryAction: ");
        v1.append(p0);
        String v1 = v1.toString();
        this.logger.debug(v1);
        OSChannelTracker v0 = this.trackerFactory.getChannelByEntryAction(p0);
        List v1 = this.trackerFactory.getChannelsToResetByEntryAction(p0);
        ArrayList v2 = new ArrayList();
        if (v0 != 0) {
            OSInfluence v4 = v0.getCurrentSessionInfluence();
            if (p1 == 0) {
                String p1 = v0.getDirectId();
            }
            boolean p1 = this.setSession(v0, OSInfluenceType.DIRECT, p1, 0);
        } else {
        }
        if (0 != 0) {
            StringBuilder v0 = new StringBuilder();
            v0.append("OneSignal SessionManager attemptSessionUpgrade channel updated, search for ending direct influences on channels: ");
            v0.append(v1);
            String v0 = v0.toString();
            this.logger.debug(v0);
            v2.add(0);
            Iterator p1 = v1.iterator();
            boolean v0 = p1.hasNext();
            if (v0 != 0) {
                Object v0 = p1.next();
                OSInfluenceType v4 = ((OSChannelTracker) v0).getInfluenceType();
                boolean v4 = v4.isDirect();
                if (v4 == 0) { /* -> :cond_5c */ }
                OSInfluence v4 = ((OSChannelTracker) v0).getCurrentSessionInfluence();
                v2.add(v4);
                ((OSChannelTracker) v0).resetAndInitInfluence();
                // loop back -> :goto_5c
            }
        }
        this.logger.debug("OneSignal SessionManager attemptSessionUpgrade try UNATTRIBUTED to INDIRECT upgrade");
        Iterator p1 = v1.iterator();
        boolean v0 = p1.hasNext();
        if (v0 != 0) {
            Object v0 = p1.next();
            OSInfluenceType v1 = ((OSChannelTracker) v0).getInfluenceType();
            boolean v1 = v1.isUnattributed();
            if (v1 == 0) { /* -> :cond_88 */ }
            JSONArray v1 = ((OSChannelTracker) v0).getLastReceivedIds();
            int v4 = v1.length();
            if (v4 <= 0) { /* -> :cond_88 */ }
            boolean v4 = p0.isAppClose();
            if (v4 != 0) { /* -> :cond_88 */ }
            OSInfluence v4 = ((OSChannelTracker) v0).getCurrentSessionInfluence();
            boolean v0 = this.setSession(((OSChannelTracker) v0), OSInfluenceType.INDIRECT, 0, v1);
            if (v0 == 0) { /* -> :cond_88 */ }
            v2.add(v4);
            // loop back -> :goto_88
        }
        StringBuilder p1 = new StringBuilder();
        p1.append("Trackers after update attempt: ");
        List v0 = this.trackerFactory.getChannels();
        String v0 = v0.toString();
        p1.append(v0);
        String p1 = p1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, p1);
        this.sendSessionEndingWithInfluences(v2);
    }

    // Signature: (Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;)V
    private void sendSessionEndingWithInfluences(java.util.List p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("OneSignal SessionManager sendSessionEndingWithInfluences with influences: ");
        v1.append(p0);
        String v1 = v1.toString();
        this.logger.debug(v1);
        int v0 = p0.size();
        if (v0 > 0) {
            OSSessionManager$1 v1 = new OSSessionManager$1(this, p0);
            Thread v0 = new Thread(v1, "OS_END_CURRENT_SESSION");
            v0.start();
        }
    }

    private boolean setSession(com.onesignal.influence.data.OSChannelTracker p0, com.onesignal.influence.domain.OSInfluenceType p1, String p2, org.json.JSONArray p3) {
        boolean v0 = this.willChangeSession(p0, p1, p2, p3);
        if (v0 == 0) {
            return 0;
        }
        StringBuilder v1 = new StringBuilder();
        v1.append("OSChannelTracker changed: ");
        String v2 = 0.getIdTag();
        v1.append(v2);
        v1.append("\nfrom:\ninfluenceType: ");
        OSInfluenceType v2 = 0.getInfluenceType();
        v1.append(v2);
        v1.append(", directNotificationId: ");
        String v3 = 0.getDirectId();
        v1.append(v3);
        v1.append(", indirectNotificationIds: ");
        JSONArray v4 = 0.getIndirectIds();
        v1.append(v4);
        v1.append("\nto:\ninfluenceType: ");
        v1.append(p1);
        v1.append(", directNotificationId: ");
        v1.append(p2);
        v1.append(", indirectNotificationIds: ");
        v1.append(p3);
        String v1 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
        0.setInfluenceType(p1);
        0.setDirectId(p2);
        0.setIndirectIds(p3);
        0.cacheState();
        StringBuilder p0 = new StringBuilder();
        p0.append("Trackers changed to: ");
        List p1 = this.trackerFactory.getChannels();
        String p1 = p1.toString();
        p0.append(p1);
        String p0 = p0.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, p0);
        return 1;
    }

    private boolean willChangeSession(com.onesignal.influence.data.OSChannelTracker p0, com.onesignal.influence.domain.OSInfluenceType p1, String p2, org.json.JSONArray p3) {
        OSInfluenceType v0 = p0.getInfluenceType();
        boolean p1 = p1.equals(v0);
        if (p1 == 0) {
            return 1;
        }
        OSInfluenceType p1 = p0.getInfluenceType();
        boolean v1 = p1.isDirect();
        if (v1 != 0) {
            String v1 = p0.getDirectId();
            if (v1 != 0) {
                String v1 = p0.getDirectId();
                boolean p2 = v1.equals(p2);
                if (p2 == 0) {
                    return 1;
                }
            }
        }
        boolean p1 = p1.isIndirect();
        if (p1 != 0) {
            JSONArray p1 = p0.getIndirectIds();
            if (p1 != 0) {
                JSONArray p1 = p0.getIndirectIds();
                int p1 = p1.length();
                if (p1 > 0) {
                    JSONArray p0 = p0.getIndirectIds();
                    boolean p0 = JSONUtils.compareJSONArrays(p0, p3);
                    if (p0 == 0) {
                    } else {
                    }
                    return 0;
                }
            }
        }
    }

    // Signature: (Lorg/json/JSONObject;Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;)V
    void addSessionIds(org.json.JSONObject p0, java.util.List p1) {
        StringBuilder v1 = new StringBuilder();
        v1.append("OneSignal SessionManager addSessionData with influences: ");
        String v2 = p1.toString();
        v1.append(v2);
        String v1 = v1.toString();
        this.logger.debug(v1);
        this.trackerFactory.addSessionData(p0, p1);
        StringBuilder v0 = new StringBuilder();
        v0.append("OneSignal SessionManager addSessionIds on jsonObject: ");
        v0.append(p0);
        String p0 = v0.toString();
        this.logger.debug(p0);
    }

    void attemptSessionUpgrade(com.onesignal.OneSignal$AppEntryAction p0) {
        this.attemptSessionUpgrade(p0, 0);
    }

    // Signature: ()Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;
    java.util.List getInfluences() {
        List v0 = this.trackerFactory.getInfluences();
        return v0;
    }

    // Signature: ()Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;
    java.util.List getSessionInfluences() {
        List v0 = this.trackerFactory.getSessionInfluences();
        return v0;
    }

    void initSessionFromCache() {
        this.trackerFactory.initFromCache();
    }

    void onDirectInfluenceFromIAMClick(String p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("OneSignal SessionManager onDirectInfluenceFromIAMClick messageId: ");
        v1.append(p0);
        String v1 = v1.toString();
        this.logger.debug(v1);
        OSChannelTracker v0 = this.trackerFactory.getIAMChannelTracker();
        this.setSession(v0, OSInfluenceType.DIRECT, p0, 0);
    }

    void onDirectInfluenceFromIAMClickFinished() {
        this.logger.debug("OneSignal SessionManager onDirectInfluenceFromIAMClickFinished");
        OSChannelTracker v0 = this.trackerFactory.getIAMChannelTracker();
        v0.resetAndInitInfluence();
    }

    void onDirectInfluenceFromNotificationOpen(com.onesignal.OneSignal$AppEntryAction p0, String p1) {
        StringBuilder v1 = new StringBuilder();
        v1.append("OneSignal SessionManager onDirectInfluenceFromNotificationOpen notificationId: ");
        v1.append(p1);
        String v1 = v1.toString();
        this.logger.debug(v1);
        if (p1 != 0) {
            boolean v0 = p1.isEmpty();
            if (v0 != 0) {
            } else {
                this.attemptSessionUpgrade(p0, p1);
            }
        }
    }

    void onInAppMessageReceived(String p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("OneSignal SessionManager onInAppMessageReceived messageId: ");
        v1.append(p0);
        String v1 = v1.toString();
        this.logger.debug(v1);
        OSChannelTracker v0 = this.trackerFactory.getIAMChannelTracker();
        v0.saveLastId(p0);
        v0.resetAndInitInfluence();
    }

    void onNotificationReceived(String p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("OneSignal SessionManager onNotificationReceived notificationId: ");
        v1.append(p0);
        String v1 = v1.toString();
        this.logger.debug(v1);
        if (p0 != 0) {
            boolean v0 = p0.isEmpty();
            if (v0 != 0) {
            } else {
                OSChannelTracker v0 = this.trackerFactory.getNotificationChannelTracker();
                v0.saveLastId(p0);
            }
        }
    }

    void restartSessionIfNeeded(com.onesignal.OneSignal$AppEntryAction p0) {
        List v0 = this.trackerFactory.getChannelsToResetByEntryAction(p0);
        ArrayList v1 = new ArrayList();
        StringBuilder v3 = new StringBuilder();
        v3.append("OneSignal SessionManager restartSessionIfNeeded with entryAction: ");
        v3.append(p0);
        v3.append("\n channelTrackers: ");
        String p0 = v0.toString();
        v3.append(p0);
        String p0 = v3.toString();
        this.logger.debug(p0);
        Iterator p0 = v0.iterator();
        boolean v0 = p0.hasNext();
        if (v0 != 0) {
            Object v0 = p0.next();
            JSONArray v2 = ((OSChannelTracker) v0).getLastReceivedIds();
            StringBuilder v4 = new StringBuilder();
            v4.append("OneSignal SessionManager restartSessionIfNeeded lastIds: ");
            v4.append(v2);
            String v4 = v4.toString();
            this.logger.debug(v4);
            OSInfluence v3 = ((OSChannelTracker) v0).getCurrentSessionInfluence();
            int v4 = v2.length();
            if (v4 > 0) {
                boolean v0 = this.setSession(((OSChannelTracker) v0), OSInfluenceType.INDIRECT, 0, v2);
            } else {
                boolean v0 = this.setSession(v0, OSInfluenceType.UNATTRIBUTED, 0, 0);
            }
            if (v0 == 0) { /* -> :cond_31 */ }
            v1.add(v3);
            // loop back -> :goto_31
        }
        this.sendSessionEndingWithInfluences(v1);
    }

    // === Inner / Anonymous Class: OSSessionManager$1 ===
    // Source file: SourceFile
    class OSSessionManager$1 implements Runnable {
        final com.onesignal.OSSessionManager this$0;
        final java.util.List val$endingInfluences;

        OSSessionManager$1(com.onesignal.OSSessionManager p0, java.util.List p1) {
            this.this$0 = p0;
            this.val$endingInfluences = p1;
            super();
        }

        public void run() {
            Thread v0 = Thread.currentThread();
            v0.setPriority(10);
            OSSessionManager$SessionListener v0 = OSSessionManager.access$000(this.this$0);
            v0.onSessionEnding(this.val$endingInfluences);
        }

    }

    // === Inner / Anonymous Class: OSSessionManager$SessionListener ===
    // Source file: SourceFile
    public abstract interface OSSessionManager$SessionListener {
        // Signature: (Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;)V
        public abstract void onSessionEnding(java.util.List p0);

    }
}
