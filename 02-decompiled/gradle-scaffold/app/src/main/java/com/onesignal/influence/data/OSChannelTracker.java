package com.onesignal.influence.data;

import com.onesignal.OSLogger;
import com.onesignal.OSTime;
import com.onesignal.influence.domain.OSInfluence;
import com.onesignal.influence.domain.OSInfluenceChannel;
import com.onesignal.influence.domain.OSInfluenceType;
import kotlin.jvm.internal.t;
import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
public abstract class OSChannelTracker {
    private com.onesignal.influence.data.OSInfluenceDataRepository dataRepository;
    private String directId;
    private org.json.JSONArray indirectIds;
    private com.onesignal.influence.domain.OSInfluenceType influenceType;
    private com.onesignal.OSLogger logger;
    private com.onesignal.OSTime timeProvider;

    public OSChannelTracker(com.onesignal.influence.data.OSInfluenceDataRepository p0, com.onesignal.OSLogger p1, com.onesignal.OSTime p2) {
        t.f(p0, "dataRepository");
        t.f(p1, "logger");
        t.f(p2, "timeProvider");
        super();
        this.dataRepository = p0;
        this.logger = p1;
        this.timeProvider = p2;
    }

    private final boolean isDirectSessionEnabled() {
        boolean v0 = this.dataRepository.isDirectInfluenceEnabled();
        return v0;
    }

    private final boolean isIndirectSessionEnabled() {
        boolean v0 = this.dataRepository.isIndirectInfluenceEnabled();
        return v0;
    }

    private final boolean isUnattributedSessionEnabled() {
        boolean v0 = this.dataRepository.isUnattributedInfluenceEnabled();
        return v0;
    }

    public abstract void addSessionData(org.json.JSONObject p0, com.onesignal.influence.domain.OSInfluence p1);

    public abstract void cacheState();

    public boolean equals(Object p0) {
        if (this == p0) {
            return 1;
        }
        if (p0 != 0) {
            Class v2 = this.getClass();
            Class v3 = p0.getClass();
            boolean v2 = t.a(v2, v3);
            if ((v2 ^ 1) != 0) {
            } else {
                if (this.influenceType == ((OSChannelTracker) p0).influenceType) {
                    String p0 = ((OSChannelTracker) p0).getIdTag();
                    String v2 = this.getIdTag();
                    boolean p0 = t.a(p0, v2);
                    if (p0 != 0) {
                    } else {
                    }
                    return 0;
                    return 0;
                }
            }
        }
    }

    public abstract int getChannelLimit();

    public abstract com.onesignal.influence.domain.OSInfluenceChannel getChannelType();

    public final com.onesignal.influence.domain.OSInfluence getCurrentSessionInfluence() {
        OSInfluenceChannel v1 = this.getChannelType();
        OSInfluence v0 = new OSInfluence(v1, OSInfluenceType.DISABLED, 0);
        if (this.influenceType == 0) {
            this.initInfluencedTypeFromCache();
        }
        if (this.influenceType != 0) {
        }
        boolean v1 = this.influenceType.isDirect();
        if (v1 != 0) {
            boolean v1 = this.isDirectSessionEnabled();
            if (v1 != 0) {
                JSONArray v1 = new JSONArray();
                JSONArray v1 = v1.put(this.directId);
                v0.setIds(v1);
                v0.setInfluenceType(OSInfluenceType.DIRECT);
                boolean v1 = this.directId.isIndirect();
                if (v1 != 0) {
                    boolean v1 = this.isIndirectSessionEnabled();
                    if (v1 != 0) {
                        v0.setIds(this.indirectIds);
                        v0.setInfluenceType(OSInfluenceType.INDIRECT);
                        boolean v1 = this.isUnattributedSessionEnabled();
                        if (v1 != 0) {
                            v0.setInfluenceType(OSInfluenceType.UNATTRIBUTED);
                        }
                    }
                    return v0;
                }
            }
        }
    }

    protected final com.onesignal.influence.data.OSInfluenceDataRepository getDataRepository() {
        return this.dataRepository;
    }

    public final String getDirectId() {
        return this.directId;
    }

    public abstract String getIdTag();

    public abstract int getIndirectAttributionWindow();

    public final org.json.JSONArray getIndirectIds() {
        return this.indirectIds;
    }

    public final com.onesignal.influence.domain.OSInfluenceType getInfluenceType() {
        return this.influenceType;
    }

    public abstract org.json.JSONArray getLastChannelObjects();

    public abstract org.json.JSONArray getLastChannelObjectsReceivedByNewId(String p0);

    public final org.json.JSONArray getLastReceivedIds() {
        JSONArray v0 = new JSONArray();
        try {
            JSONArray v1 = this.getLastChannelObjects();
            StringBuilder v3 = new StringBuilder();
            v3.append("OneSignal ChannelTracker getLastReceivedIds lastChannelObjectReceived: ");
            v3.append(v1);
            String v3 = v3.toString();
            this.logger.debug(v3);
            int v2 = this.getIndirectAttributionWindow();
            long v4 = this.timeProvider.getCurrentTimeMillis();
            int v6 = v1.length();
            if (0 < v6) {
                JSONObject v8 = v1.getJSONObject(0);
                long v9 = v8.getLong("time");
                if (Double.compare((v4 - v9), (((long) (v2 * 60)) * 1000)) <= 0) {
                    String v9 = this.getIdTag();
                    String v8 = v8.getString(v9);
                    v0.put(v8);
                }
            }
            // loop back -> :goto_34
            catch (JSONException e) {
                this.logger.error("Generating tracker getLastReceivedIds JSONObject ", e);
                return v0;
            }
        }
    }

    public final com.onesignal.OSLogger getLogger() {
        return this.logger;
    }

    public int hashCode() {
        if (this.influenceType != 0) {
            int v0 = this.influenceType.hashCode();
        } else {
        }
        String v1 = this.getIdTag();
        int v1 = v1.hashCode();
        return ((0 * 31) + v1);
    }

    public abstract void initInfluencedTypeFromCache();

    public final void resetAndInitInfluence() {
        this.directId = 0;
        JSONArray v0 = this.getLastReceivedIds();
        this.indirectIds = v0;
        if (v0 != 0) {
            int v0 = v0.length();
        } else {
        }
        if (0 > 0) {
        } else {
        }
        this.influenceType = OSInfluenceType.UNATTRIBUTED;
        this.cacheState();
        StringBuilder v1 = new StringBuilder();
        v1.append("OneSignal OSChannelTracker resetAndInitInfluence: ");
        String v2 = this.getIdTag();
        v1.append(v2);
        v1.append(" finish with influenceType: ");
        v1.append(this.influenceType);
        String v1 = v1.toString();
        this.logger.debug(v1);
    }

    public abstract void saveChannelObjects(org.json.JSONArray p0);

    public final void saveLastId(String p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("OneSignal OSChannelTracker for: ");
        String v3 = this.getIdTag();
        v1.append(v3);
        v1.append(" saveLastId: ");
        v1.append(p0);
        String v1 = v1.toString();
        this.logger.debug(v1);
        if (p0 != 0) {
            int v0 = p0.length();
            if (v0 == 0) {
            } else {
            }
            if (0 != 0) {
            } else {
                JSONArray v0 = this.getLastChannelObjectsReceivedByNewId(p0);
                StringBuilder v3 = new StringBuilder();
                v3.append("OneSignal OSChannelTracker for: ");
                String v4 = this.getIdTag();
                v3.append(v4);
                v3.append(" saveLastId with lastChannelObjectsReceived: ");
                v3.append(v0);
                String v3 = v3.toString();
                this.logger.debug(v3);
                try {
                    JSONObject v3 = new JSONObject();
                    String v4 = this.getIdTag();
                    JSONObject p0 = v3.put(v4, p0);
                    long v4 = this.timeProvider.getCurrentTimeMillis();
                    JSONObject p0 = p0.put("time", v4, v5);
                    v0.put(p0);
                }
                int p0 = v0.length();
                int v1 = this.getChannelLimit();
                if (p0 > v1) {
                    int p0 = v0.length();
                    int v1 = this.getChannelLimit();
                    JSONArray v1 = new JSONArray();
                    int v3 = v0.length();
                    if ((p0 - v1) < v3) {
                        try {
                            Object v4 = v0.get((p0 - v1));
                            v1.put(v4);
                        }
                        catch (JSONException e) {
                            this.logger.error("Generating tracker lastChannelObjectsReceived get JSONObject ", e);
                            // loop back -> :goto_8d
                            StringBuilder v1 = new StringBuilder();
                            v1.append("OneSignal OSChannelTracker for: ");
                            String v2 = this.getIdTag();
                            v1.append(v2);
                            v1.append(" with channelObjectToSave: ");
                            v1.append(v1);
                            String v1 = v1.toString();
                            this.logger.debug(v1);
                            this.saveChannelObjects(v1);
                            return;
                            catch (JSONException e) {
                                this.logger.error("Generating tracker newInfluenceId JSONObject ", e);
                            }
                        }
                    }
                }
            }
        }
    }

    protected final void setDataRepository(com.onesignal.influence.data.OSInfluenceDataRepository p0) {
        t.f(p0, "<set-?>");
        this.dataRepository = p0;
    }

    public final void setDirectId(String p0) {
        this.directId = p0;
    }

    public final void setIndirectIds(org.json.JSONArray p0) {
        this.indirectIds = p0;
    }

    public final void setInfluenceType(com.onesignal.influence.domain.OSInfluenceType p0) {
        this.influenceType = p0;
    }

    public final void setLogger(com.onesignal.OSLogger p0) {
        t.f(p0, "<set-?>");
        this.logger = p0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("OSChannelTracker{tag=");
        String v1 = this.getIdTag();
        v0.append(v1);
        v0.append(", influenceType=");
        v0.append(this.influenceType);
        v0.append(", indirectIds=");
        v0.append(this.indirectIds);
        v0.append(", directId=");
        v0.append(this.directId);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}