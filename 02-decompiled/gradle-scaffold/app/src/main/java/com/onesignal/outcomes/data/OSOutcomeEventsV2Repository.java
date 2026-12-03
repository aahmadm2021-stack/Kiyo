package com.onesignal.outcomes.data;

import com.onesignal.OSLogger;
import com.onesignal.outcomes.domain.OSOutcomeEventParams;
import kotlin.jvm.internal.t;
import org.json.JSONObject;

// Source file: SourceFile
public final class OSOutcomeEventsV2Repository extends com.onesignal.outcomes.data.OSOutcomeEventsRepository {
    public OSOutcomeEventsV2Repository(com.onesignal.OSLogger p0, com.onesignal.outcomes.data.OSOutcomeEventsCache p1, com.onesignal.outcomes.data.OutcomeEventsService p2) {
        t.f(p0, "logger");
        t.f(p1, "outcomeEventsCache");
        t.f(p2, "outcomeEventsService");
        super(p0, p1, p2);
    }

    public void requestMeasureOutcomeEvent(String p0, int p1, com.onesignal.outcomes.domain.OSOutcomeEventParams p2, com.onesignal.OneSignalApiResponseHandler p3) {
        t.f(p0, "appId");
        t.f(p2, "event");
        t.f(p3, "responseHandler");
        try {
            JSONObject p2 = p2.toJSONObject();
            JSONObject p0 = p2.put("app_id", p0);
            JSONObject p0 = p0.put("device_type", p1);
            OutcomeEventsService p1 = this.getOutcomeEventsService();
            t.e(p0, "jsonObject");
            p1.sendOutcomeEvent(p0, p3);
        }
        catch (JSONException e) {
            OSLogger p1 = this.getLogger();
            p1.error("Generating indirect outcome:JSON Failed.", e);
        }
    }

}