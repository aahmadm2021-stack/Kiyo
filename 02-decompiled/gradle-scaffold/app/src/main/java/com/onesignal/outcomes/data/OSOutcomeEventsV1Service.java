package com.onesignal.outcomes.data;

import com.onesignal.OneSignalAPIClient;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class OSOutcomeEventsV1Service extends com.onesignal.outcomes.data.OSOutcomeEventsClient {
    public OSOutcomeEventsV1Service(com.onesignal.OneSignalAPIClient p0) {
        t.f(p0, "client");
        super(p0);
    }

    public void sendOutcomeEvent(org.json.JSONObject p0, com.onesignal.OneSignalApiResponseHandler p1) {
        t.f(p0, "jsonObject");
        t.f(p1, "responseHandler");
        OneSignalAPIClient v0 = this.getClient();
        v0.post("outcomes/measure", p0, p1);
    }

}