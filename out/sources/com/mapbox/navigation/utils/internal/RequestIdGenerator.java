package com.mapbox.navigation.utils.internal;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/mapbox/navigation/utils/internal/RequestIdGenerator;", "", "()V", "lastRequestId", "", "generateRequestId", "libnavigation-util_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
final class RequestIdGenerator {
    private long lastRequestId;

    public final long generateRequestId() {
        long j7 = this.lastRequestId + 1;
        this.lastRequestId = j7;
        return j7;
    }
}
