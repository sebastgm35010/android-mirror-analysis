package com.mapbox.navigation.core.telemetry.events;

import android.annotation.SuppressLint;
import com.mapbox.bindgen.Value;
import com.mapbox.navigation.base.metrics.NavigationMetrics;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u0015H\u0014J\r\u0010\u0017\u001a\u00020\u0006H\u0010¢\u0006\u0002\b\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/events/NavigationCancelEvent;", "Lcom/mapbox/navigation/core/telemetry/events/NavigationEvent;", "phoneState", "Lcom/mapbox/navigation/core/telemetry/events/PhoneState;", "(Lcom/mapbox/navigation/core/telemetry/events/PhoneState;)V", "arrivalTimestamp", "", "getArrivalTimestamp", "()Ljava/lang/String;", "setArrivalTimestamp", "(Ljava/lang/String;)V", "comment", "getComment", "setComment", "rating", "", "getRating", "()I", "setRating", "(I)V", "customFields", "", "Lcom/mapbox/bindgen/Value;", "getEventName", "getEventName$libnavigation_core_release", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SuppressLint({"ParcelCreator"})
public final class NavigationCancelEvent extends NavigationEvent {

    @Nullable
    private String arrivalTimestamp;

    @NotNull
    private String comment;
    private int rating;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationCancelEvent(@NotNull PhoneState phoneState) {
        super(phoneState);
        Intrinsics.j(phoneState, "phoneState");
        this.comment = "";
    }

    @Override // com.mapbox.navigation.core.telemetry.events.NavigationEvent
    @NotNull
    protected Map<String, Value> customFields() {
        HashMap map = new HashMap();
        String arrivalTimestamp = getArrivalTimestamp();
        if (arrivalTimestamp != null) {
            map.put("arrivalTimestamp", CoreTelemetryEventUtilsKt.toValue(arrivalTimestamp));
        }
        map.put("rating", CoreTelemetryEventUtilsKt.toValue(getRating()));
        map.put("comment", CoreTelemetryEventUtilsKt.toValue(getComment()));
        return map;
    }

    @Nullable
    public final String getArrivalTimestamp() {
        return this.arrivalTimestamp;
    }

    @NotNull
    public final String getComment() {
        return this.comment;
    }

    @Override // com.mapbox.navigation.core.telemetry.events.NavigationEvent
    @NotNull
    public String getEventName$libnavigation_core_release() {
        return NavigationMetrics.CANCEL_SESSION;
    }

    public final int getRating() {
        return this.rating;
    }

    public final void setArrivalTimestamp(@Nullable String str) {
        this.arrivalTimestamp = str;
    }

    public final void setComment(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.comment = str;
    }

    public final void setRating(int i7) {
        this.rating = i7;
    }
}
