package com.onesignal.outcomes.domain;

// Source file: SourceFile
public abstract interface OSOutcomeEventsRepository {
    public abstract void cleanCachedUniqueOutcomeEventNotifications(String p0, String p1);

    // Signature: (Ljava/lang/String;Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;)Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;
    public abstract java.util.List getNotCachedUniqueOutcome(String p0, java.util.List p1);

    // Signature: ()Ljava/util/List<Lcom/onesignal/outcomes/domain/OSOutcomeEventParams;>;
    public abstract java.util.List getSavedOutcomeEvents();

    // Signature: ()Ljava/util/Set<Ljava/lang/String;>;
    public abstract java.util.Set getUnattributedUniqueOutcomeEventsSent();

    public abstract void removeEvent(com.onesignal.outcomes.domain.OSOutcomeEventParams p0);

    public abstract void requestMeasureOutcomeEvent(String p0, int p1, com.onesignal.outcomes.domain.OSOutcomeEventParams p2, com.onesignal.OneSignalApiResponseHandler p3);

    public abstract void saveOutcomeEvent(com.onesignal.outcomes.domain.OSOutcomeEventParams p0);

    // Signature: (Ljava/util/Set<Ljava/lang/String;>;)V
    public abstract void saveUnattributedUniqueOutcomeEventsSent(java.util.Set p0);

    public abstract void saveUniqueOutcomeNotifications(com.onesignal.outcomes.domain.OSOutcomeEventParams p0);

}