package com.mapbox.navigation.base.metrics;

import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0002R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/base/metrics/NavigationMetrics;", "", "()V", "APP_USER_TURNSTILE", "", "getAPP_USER_TURNSTILE$annotations", "ARRIVE", "CANCEL_SESSION", "CUSTOM_EVENT", "DEPART", "FASTER_ROUTE", "FEEDBACK", "FREE_DRIVE", "INITIAL_GPS", "REROUTE", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NavigationMetrics {

    @NotNull
    public static final String APP_USER_TURNSTILE = "appUserTurnstile";

    @NotNull
    public static final String ARRIVE = "navigation.arrive";

    @NotNull
    public static final String CANCEL_SESSION = "navigation.cancel";

    @NotNull
    public static final String CUSTOM_EVENT = "navigation.customEvent";

    @NotNull
    public static final String DEPART = "navigation.depart";

    @NotNull
    public static final String FASTER_ROUTE = "navigation.fasterRoute";

    @NotNull
    public static final String FEEDBACK = "navigation.feedback";

    @NotNull
    public static final String FREE_DRIVE = "navigation.freeDrive";

    @NotNull
    public static final String INITIAL_GPS = "initial_gps_event";

    @NotNull
    public static final NavigationMetrics INSTANCE = new NavigationMetrics();

    @NotNull
    public static final String REROUTE = "navigation.reroute";

    private NavigationMetrics() {
    }

    @Deprecated(message = "APP_USER_TURNSTILE event is handled under and not available on the client-side")
    public static /* synthetic */ void getAPP_USER_TURNSTILE$annotations() {
    }
}
