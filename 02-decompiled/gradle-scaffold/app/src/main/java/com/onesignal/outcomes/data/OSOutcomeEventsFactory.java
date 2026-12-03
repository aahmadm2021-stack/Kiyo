package com.onesignal.outcomes.data;

import com.onesignal.outcomes.domain.OSOutcomeEventsRepository;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class OSOutcomeEventsFactory {
    private final com.onesignal.OneSignalAPIClient apiClient;
    private final com.onesignal.OSLogger logger;
    private final com.onesignal.outcomes.data.OSOutcomeEventsCache outcomeEventsCache;
    private com.onesignal.outcomes.domain.OSOutcomeEventsRepository repository;

    public OSOutcomeEventsFactory(com.onesignal.OSLogger p0, com.onesignal.OneSignalAPIClient p1, com.onesignal.OneSignalDb p2, com.onesignal.OSSharedPreferences p3) {
        t.f(p0, "logger");
        t.f(p1, "apiClient");
        super();
        this.logger = p0;
        this.apiClient = p1;
        t.c(p2);
        t.c(p3);
        OSOutcomeEventsCache p1 = new OSOutcomeEventsCache(p0, p2, p3);
        this.outcomeEventsCache = p1;
    }

    private final com.onesignal.outcomes.data.OSOutcomeEventsRepository createRepository() {
        boolean v0 = this.outcomeEventsCache.isOutcomesV2ServiceEnabled();
        if (v0 != 0) {
            OSOutcomeEventsV2Service v3 = new OSOutcomeEventsV2Service(this.apiClient);
            OSOutcomeEventsV2Repository v0 = new OSOutcomeEventsV2Repository(this.logger, this.outcomeEventsCache, v3);
        } else {
            OSOutcomeEventsV1Service v3 = new OSOutcomeEventsV1Service(this.apiClient);
            OSOutcomeEventsV1Repository v0 = new OSOutcomeEventsV1Repository(this.logger, this.outcomeEventsCache, v3);
        }
        return v0;
    }

    private final com.onesignal.outcomes.domain.OSOutcomeEventsRepository validateRepositoryVersion() {
        boolean v0 = this.outcomeEventsCache.isOutcomesV2ServiceEnabled();
        if (v0 == 0) {
            if ((this.repository instanceof OSOutcomeEventsV1Repository) != 0) {
                t.c(this.repository);
                return this.repository;
            }
        }
        boolean v0 = this.outcomeEventsCache.isOutcomesV2ServiceEnabled();
        if (v0 != 0) {
            if ((this.repository instanceof OSOutcomeEventsV2Repository) != 0) {
                t.c(this.repository);
                return this.repository;
            }
        }
        OSOutcomeEventsRepository v0 = this.createRepository();
        return v0;
    }

    public final com.onesignal.outcomes.domain.OSOutcomeEventsRepository getRepository() {
        if (this.repository != 0) {
            OSOutcomeEventsRepository v0 = this.validateRepositoryVersion();
        } else {
            OSOutcomeEventsRepository v0 = this.createRepository();
        }
        return v0;
    }

}