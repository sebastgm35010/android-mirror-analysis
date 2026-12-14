package com.mapbox.navigation.core.history.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/core/history/model/HistoryEventPushHistoryRecord;", "Lcom/mapbox/navigation/core/history/model/HistoryEvent;", "eventTimestamp", "", "type", "", "properties", "(DLjava/lang/String;Ljava/lang/String;)V", "getEventTimestamp", "()D", "getProperties", "()Ljava/lang/String;", "getType", "equals", "", "other", "", "hashCode", "", "toString", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class HistoryEventPushHistoryRecord implements HistoryEvent {
    private final double eventTimestamp;

    @NotNull
    private final String properties;

    @NotNull
    private final String type;

    public HistoryEventPushHistoryRecord(double d7, @NotNull String type, @NotNull String properties) {
        Intrinsics.j(type, "type");
        Intrinsics.j(properties, "properties");
        this.eventTimestamp = d7;
        this.type = type;
        this.properties = properties;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(HistoryEventPushHistoryRecord.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.history.model.HistoryEventPushHistoryRecord");
        }
        HistoryEventPushHistoryRecord historyEventPushHistoryRecord = (HistoryEventPushHistoryRecord) other;
        return Intrinsics.e(this.type, historyEventPushHistoryRecord.type) && Intrinsics.e(this.properties, historyEventPushHistoryRecord.properties);
    }

    @Override // com.mapbox.navigation.core.history.model.HistoryEvent
    public double getEventTimestamp() {
        return this.eventTimestamp;
    }

    @NotNull
    public final String getProperties() {
        return this.properties;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.properties.hashCode();
    }

    @NotNull
    public String toString() {
        return "HistoryEventPushHistoryRecord(type=" + this.type + ", properties=" + this.properties + ')';
    }
}
