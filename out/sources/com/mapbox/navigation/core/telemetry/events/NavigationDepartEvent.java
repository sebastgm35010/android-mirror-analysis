package com.mapbox.navigation.core.telemetry.events;

import android.annotation.SuppressLint;
import com.mapbox.bindgen.Value;
import com.mapbox.navigation.base.metrics.NavigationMetrics;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0014J\r\u0010\t\u001a\u00020\u0007H\u0010¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/events/NavigationDepartEvent;", "Lcom/mapbox/navigation/core/telemetry/events/NavigationEvent;", "phoneState", "Lcom/mapbox/navigation/core/telemetry/events/PhoneState;", "(Lcom/mapbox/navigation/core/telemetry/events/PhoneState;)V", "customFields", "", "", "Lcom/mapbox/bindgen/Value;", "getEventName", "getEventName$libnavigation_core_release", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SuppressLint({"ParcelCreator"})
public final class NavigationDepartEvent extends NavigationEvent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationDepartEvent(@NotNull PhoneState phoneState) {
        super(phoneState);
        Intrinsics.j(phoneState, "phoneState");
    }

    @Override // com.mapbox.navigation.core.telemetry.events.NavigationEvent
    @Nullable
    protected Map<String, Value> customFields() {
        return null;
    }

    @Override // com.mapbox.navigation.core.telemetry.events.NavigationEvent
    @NotNull
    public String getEventName$libnavigation_core_release() {
        return NavigationMetrics.DEPART;
    }
}
