package com.onesignal.outcomes.data;

import com.onesignal.OSLogger;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public abstract class OSOutcomeEventsRepository implements com.onesignal.outcomes.domain.OSOutcomeEventsRepository {
    private final com.onesignal.OSLogger logger;
    private final com.onesignal.outcomes.data.OSOutcomeEventsCache outcomeEventsCache;
    private final com.onesignal.outcomes.data.OutcomeEventsService outcomeEventsService;

    public OSOutcomeEventsRepository(com.onesignal.OSLogger p0, com.onesignal.outcomes.data.OSOutcomeEventsCache p1, com.onesignal.outcomes.data.OutcomeEventsService p2) {
        t.f(p0, "logger");
        t.f(p1, "outcomeEventsCache");
        t.f(p2, "outcomeEventsService");
        super();
        this.logger = p0;
        this.outcomeEventsCache = p1;
        this.outcomeEventsService = p2;
    }

    public void cleanCachedUniqueOutcomeEventNotifications(String p0, String p1) {
        t.f(p0, "notificationTableName");
        t.f(p1, "notificationIdColumnName");
        this.outcomeEventsCache.cleanCachedUniqueOutcomeEventNotifications(p0, p1);
    }

    protected final com.onesignal.OSLogger getLogger() {
        return this.logger;
    }

    // Signature: (Ljava/lang/String;Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;)Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;
    public java.util.List getNotCachedUniqueOutcome(String p0, java.util.List p1) {
        t.f(p0, "name");
        t.f(p1, "influences");
        List p0 = this.outcomeEventsCache.getNotCachedUniqueInfluencesForOutcome(p0, p1);
        StringBuilder v0 = new StringBuilder();
        v0.append("OneSignal getNotCachedUniqueOutcome influences: ");
        v0.append(p0);
        String v0 = v0.toString();
        this.logger.debug(v0);
        return p0;
    }

    public final com.onesignal.outcomes.data.OutcomeEventsService getOutcomeEventsService() {
        return this.outcomeEventsService;
    }

    // Signature: ()Ljava/util/List<Lcom/onesignal/outcomes/domain/OSOutcomeEventParams;>;
    public java.util.List getSavedOutcomeEvents() {
        List v0 = this.outcomeEventsCache.getAllEventsToSend();
        return v0;
    }

    // Signature: ()Ljava/util/Set<Ljava/lang/String;>;
    public java.util.Set getUnattributedUniqueOutcomeEventsSent() {
        Set v0 = this.outcomeEventsCache.getUnattributedUniqueOutcomeEventsSentByChannel();
        StringBuilder v2 = new StringBuilder();
        v2.append("OneSignal getUnattributedUniqueOutcomeEventsSentByChannel: ");
        v2.append(v0);
        String v2 = v2.toString();
        this.logger.debug(v2);
        return v0;
    }

    public void removeEvent(com.onesignal.outcomes.domain.OSOutcomeEventParams p0) {
        t.f(p0, "outcomeEvent");
        this.outcomeEventsCache.deleteOldOutcomeEvent(p0);
    }

    public abstract void requestMeasureOutcomeEvent(String p0, int p1, com.onesignal.outcomes.domain.OSOutcomeEventParams p2, com.onesignal.OneSignalApiResponseHandler p3);

    public void saveOutcomeEvent(com.onesignal.outcomes.domain.OSOutcomeEventParams p0) {
        t.f(p0, "event");
        this.outcomeEventsCache.saveOutcomeEvent(p0);
    }

    // Signature: (Ljava/util/Set<Ljava/lang/String;>;)V
    public void saveUnattributedUniqueOutcomeEventsSent(java.util.Set p0) {
        t.f(p0, "unattributedUniqueOutcomeEvents");
        StringBuilder v1 = new StringBuilder();
        v1.append("OneSignal save unattributedUniqueOutcomeEvents: ");
        v1.append(p0);
        String v1 = v1.toString();
        this.logger.debug(v1);
        this.outcomeEventsCache.saveUnattributedUniqueOutcomeEventsSentByChannel(p0);
    }

    public void saveUniqueOutcomeNotifications(com.onesignal.outcomes.domain.OSOutcomeEventParams p0) {
        t.f(p0, "eventParams");
        this.outcomeEventsCache.saveUniqueOutcomeEventParams(p0);
    }

}