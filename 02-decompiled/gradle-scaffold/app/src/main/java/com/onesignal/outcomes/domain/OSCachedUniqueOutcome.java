package com.onesignal.outcomes.domain;

import kotlin.jvm.internal.t;

// Source file: SourceFile
public class OSCachedUniqueOutcome {
    private final com.onesignal.influence.domain.OSInfluenceChannel channel;
    private final String influenceId;

    public OSCachedUniqueOutcome(String p0, com.onesignal.influence.domain.OSInfluenceChannel p1) {
        t.f(p0, "influenceId");
        t.f(p1, "channel");
        super();
        this.influenceId = p0;
        this.channel = p1;
    }

    public com.onesignal.influence.domain.OSInfluenceChannel getChannel() {
        return this.channel;
    }

    public String getInfluenceId() {
        return this.influenceId;
    }

}