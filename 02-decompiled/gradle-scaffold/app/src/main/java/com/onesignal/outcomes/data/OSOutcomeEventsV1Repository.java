package com.onesignal.outcomes.data;

import com.onesignal.OSLogger;
import com.onesignal.OSOutcomeEvent;
import com.onesignal.influence.domain.OSInfluenceType;
import kotlin.jvm.internal.t;
import org.json.JSONObject;

// Source file: SourceFile
public final class OSOutcomeEventsV1Repository extends com.onesignal.outcomes.data.OSOutcomeEventsRepository {
    public OSOutcomeEventsV1Repository(com.onesignal.OSLogger p0, com.onesignal.outcomes.data.OSOutcomeEventsCache p1, com.onesignal.outcomes.data.OutcomeEventsService p2) {
        t.f(p0, "logger");
        t.f(p1, "outcomeEventsCache");
        t.f(p2, "outcomeEventsService");
        super(p0, p1, p2);
    }

    private final void requestMeasureDirectOutcomeEvent(String p0, int p1, com.onesignal.OSOutcomeEvent p2, com.onesignal.OneSignalApiResponseHandler p3) {
        try {
            JSONObject p2 = p2.toJSONObjectForMeasure();
            JSONObject p0 = p2.put("app_id", p0);
            JSONObject p0 = p0.put("device_type", p1);
            JSONObject p0 = p0.put("direct", 1);
            OutcomeEventsService p1 = this.getOutcomeEventsService();
            t.e(p0, "jsonObject");
            p1.sendOutcomeEvent(p0, p3);
        }
        catch (JSONException e) {
            OSLogger p1 = this.getLogger();
            p1.error("Generating direct outcome:JSON Failed.", e);
        }
    }

    private final void requestMeasureIndirectOutcomeEvent(String p0, int p1, com.onesignal.OSOutcomeEvent p2, com.onesignal.OneSignalApiResponseHandler p3) {
        try {
            JSONObject p2 = p2.toJSONObjectForMeasure();
            JSONObject p0 = p2.put("app_id", p0);
            JSONObject p0 = p0.put("device_type", p1);
            JSONObject p0 = p0.put("direct", 0);
            OutcomeEventsService p1 = this.getOutcomeEventsService();
            t.e(p0, "jsonObject");
            p1.sendOutcomeEvent(p0, p3);
        }
        catch (JSONException e) {
            OSLogger p1 = this.getLogger();
            p1.error("Generating indirect outcome:JSON Failed.", e);
        }
    }

    private final void requestMeasureUnattributedOutcomeEvent(String p0, int p1, com.onesignal.OSOutcomeEvent p2, com.onesignal.OneSignalApiResponseHandler p3) {
        try {
            JSONObject p2 = p2.toJSONObjectForMeasure();
            JSONObject p0 = p2.put("app_id", p0);
            JSONObject p0 = p0.put("device_type", p1);
            OutcomeEventsService p1 = this.getOutcomeEventsService();
            t.e(p0, "jsonObject");
            p1.sendOutcomeEvent(p0, p3);
        }
        catch (JSONException e) {
            OSLogger p1 = this.getLogger();
            p1.error("Generating unattributed outcome:JSON Failed.", e);
        }
    }

    public void requestMeasureOutcomeEvent(String p0, int p1, com.onesignal.outcomes.domain.OSOutcomeEventParams p2, com.onesignal.OneSignalApiResponseHandler p3) {
        t.f(p0, "appId");
        t.f(p2, "eventParams");
        t.f(p3, "responseHandler");
        OSOutcomeEvent p2 = OSOutcomeEvent.fromOutcomeEventParamsV2toOutcomeEventV1(p2);
        t.e(p2, "event");
        OSInfluenceType v0 = p2.getSession();
        if (v0 == 0) {
        } else {
            int v0 = v0.ordinal();
            if (OSOutcomeEventsV1Repository$WhenMappings.$EnumSwitchMapping$0[v0] != 1) {
                if (OSOutcomeEventsV1Repository$WhenMappings.$EnumSwitchMapping$0[v0] != 2) {
                    if (OSOutcomeEventsV1Repository$WhenMappings.$EnumSwitchMapping$0[v0] != 3) {
                    } else {
                        this.requestMeasureUnattributedOutcomeEvent(p0, p1, p2, p3);
                        this.requestMeasureIndirectOutcomeEvent(p0, p1, p2, p3);
                        this.requestMeasureDirectOutcomeEvent(p0, p1, p2, p3);
                    }
                }
            }
        }
    }

    // === Inner / Anonymous Class: OSOutcomeEventsV1Repository$WhenMappings ===
    // Source file: SourceFile
    public final class OSOutcomeEventsV1Repository$WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            OSInfluenceType[] v0 = OSInfluenceType.values();
            OSOutcomeEventsV1Repository$WhenMappings.$EnumSwitchMapping$0 = new int[][v0.length];
            int v1 = OSInfluenceType.DIRECT.ordinal();
            new int[][v0.length][v1] = 1;
            int v1 = OSInfluenceType.INDIRECT.ordinal();
            new int[][v0.length][v1] = 2;
            int v1 = OSInfluenceType.UNATTRIBUTED.ordinal();
            new int[][v0.length][v1] = 3;
        }

    }
}
