package com.onesignal.outcomes.data;

import kotlin.jvm.internal.t;

// Source file: SourceFile
public abstract class OSOutcomeEventsClient implements com.onesignal.outcomes.data.OutcomeEventsService {
    private final com.onesignal.OneSignalAPIClient client;

    public OSOutcomeEventsClient(com.onesignal.OneSignalAPIClient p0) {
        t.f(p0, "client");
        super();
        this.client = p0;
    }

    public final com.onesignal.OneSignalAPIClient getClient() {
        return this.client;
    }

    public abstract void sendOutcomeEvent(org.json.JSONObject p0, com.onesignal.OneSignalApiResponseHandler p1);

}