package com.mapbox.maps.module.telemetry;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import com.google.gson.Gson;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.common.Event;
import com.mapbox.common.EventPriority;
import com.mapbox.common.EventsServerOptions;
import com.mapbox.common.EventsService;
import com.mapbox.common.EventsServiceError;
import com.mapbox.common.EventsServiceInterface;
import com.mapbox.common.EventsServiceResponseCallback;
import com.mapbox.common.TelemetryCollectionState;
import com.mapbox.common.TelemetryService;
import com.mapbox.common.TelemetryUtils;
import com.mapbox.common.TelemetryUtilsResponseCallback;
import com.mapbox.common.TurnstileEvent;
import com.mapbox.common.UserSKUIdentifier;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.module.MapTelemetry;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 !2\u00020\u0001:\u0001!B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B/\b\u0011\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0010H\u0016J\u0012\u0010\u0015\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0013H\u0017J\u0010\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001eH\u0017J\u0010\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010 \u001a\u00020\u0013H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/mapbox/maps/module/telemetry/MapTelemetryImpl;", "Lcom/mapbox/maps/module/MapTelemetry;", "appContext", "Landroid/content/Context;", "accessToken", "", "(Landroid/content/Context;Ljava/lang/String;)V", "eventsService", "Lcom/mapbox/common/EventsServiceInterface;", "telemetryService", "Lcom/mapbox/common/TelemetryService;", "eventsServerOptions", "Lcom/mapbox/common/EventsServerOptions;", "(Landroid/content/Context;Ljava/lang/String;Lcom/mapbox/common/EventsServiceInterface;Lcom/mapbox/common/TelemetryService;Lcom/mapbox/common/EventsServerOptions;)V", "eventsServiceOptions", "disableTelemetrySession", "", "enableTelemetryCollection", "enabled", "", "onAppUserTurnstileEvent", "onPerformanceEvent", "data", "Landroid/os/Bundle;", "sendEvent", NotificationCompat.CATEGORY_EVENT, "setDebugLoggingEnabled", "debugLoggingEnabled", "setSessionIdRotationInterval", "interval", "", "setUserTelemetryRequestState", "shouldSendEvents", "Companion", "module-telemetry_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapTelemetryImpl implements MapTelemetry {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String TAG = "MapTelemetryImpl";

    @NotNull
    private final String accessToken;

    @NotNull
    private final Context appContext;

    @NotNull
    private final EventsServiceInterface eventsService;

    @NotNull
    private final EventsServerOptions eventsServiceOptions;

    @NotNull
    private final TelemetryService telemetryService;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/maps/module/telemetry/MapTelemetryImpl$Companion;", "", "()V", "TAG", "", "module-telemetry_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public MapTelemetryImpl(@NotNull Context appContext, @NotNull String accessToken) {
        Intrinsics.j(appContext, "appContext");
        Intrinsics.j(accessToken, "accessToken");
        this.appContext = appContext;
        this.accessToken = accessToken;
        EventsServerOptions eventsServerOptions = new EventsServerOptions(accessToken, com.mapbox.maps.base.BuildConfig.MAPBOX_EVENTS_USER_AGENT, null);
        this.eventsServiceOptions = eventsServerOptions;
        EventsService orCreate = EventsService.getOrCreate(eventsServerOptions);
        Intrinsics.i(orCreate, "getOrCreate(eventsServiceOptions)");
        this.eventsService = orCreate;
        TelemetryService orCreate2 = TelemetryService.getOrCreate(eventsServerOptions);
        Intrinsics.i(orCreate2, "getOrCreate(eventsServiceOptions)");
        this.telemetryService = orCreate2;
    }

    private final void enableTelemetryCollection(boolean enabled) {
        TelemetryUtils.setEventsCollectionState(enabled, new TelemetryUtilsResponseCallback() { // from class: com.mapbox.maps.module.telemetry.c
            @Override // com.mapbox.common.TelemetryUtilsResponseCallback
            public final void run(EventsServiceError eventsServiceError) {
                MapTelemetryImpl.m1856enableTelemetryCollection$lambda6(eventsServiceError);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: enableTelemetryCollection$lambda-6, reason: not valid java name */
    public static final void m1856enableTelemetryCollection$lambda6(EventsServiceError eventsServiceError) {
        if (eventsServiceError == null) {
            return;
        }
        MapboxLogger.logE(TAG, Intrinsics.s("EventsServiceError: ", eventsServiceError));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onAppUserTurnstileEvent$lambda-1, reason: not valid java name */
    public static final void m1857onAppUserTurnstileEvent$lambda1(EventsServiceError eventsServiceError) {
        if (eventsServiceError == null) {
            return;
        }
        MapboxLogger.logE(TAG, Intrinsics.s("EventsServiceError: ", eventsServiceError));
    }

    private final void sendEvent(String event) {
        Expected<String, Value> expectedFromJson = Value.fromJson(event);
        Intrinsics.i(expectedFromJson, "fromJson(event)");
        Value value = expectedFromJson.getValue();
        Event event2 = value != null ? new Event(EventPriority.QUEUED, value, null) : null;
        if (event2 != null) {
            this.eventsService.sendEvent(event2, new EventsServiceResponseCallback() { // from class: com.mapbox.maps.module.telemetry.b
                @Override // com.mapbox.common.EventsServiceResponseCallback
                public final void run(EventsServiceError eventsServiceError) {
                    MapTelemetryImpl.m1858sendEvent$lambda4(eventsServiceError);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: sendEvent$lambda-4, reason: not valid java name */
    public static final void m1858sendEvent$lambda4(EventsServiceError eventsServiceError) {
        if (eventsServiceError == null) {
            return;
        }
        MapboxLogger.logE(TAG, Intrinsics.s("EventsServiceError: ", eventsServiceError));
    }

    private final boolean shouldSendEvents() {
        return TelemetryUtils.getClientServerEventsCollectionState(this.eventsServiceOptions) != TelemetryCollectionState.TURNSTILE_EVENTS_ONLY;
    }

    @Override // com.mapbox.maps.module.MapTelemetry
    public void disableTelemetrySession() {
        enableTelemetryCollection(false);
    }

    @Override // com.mapbox.maps.module.MapTelemetry
    public void onAppUserTurnstileEvent() {
        this.eventsService.sendTurnstileEvent(new TurnstileEvent(UserSKUIdentifier.MAPS_MAUS, com.mapbox.maps.base.BuildConfig.MAPBOX_SDK_IDENTIFIER, com.mapbox.maps.base.BuildConfig.MAPBOX_SDK_VERSION), new EventsServiceResponseCallback() { // from class: com.mapbox.maps.module.telemetry.a
            @Override // com.mapbox.common.EventsServiceResponseCallback
            public final void run(EventsServiceError eventsServiceError) {
                MapTelemetryImpl.m1857onAppUserTurnstileEvent$lambda1(eventsServiceError);
            }
        });
        if (shouldSendEvents()) {
            String json = new Gson().toJson(MapEventFactory.INSTANCE.buildMapLoadEvent(new PhoneState(this.appContext)));
            Intrinsics.i(json, "Gson().toJson(mapLoadEvent)");
            sendEvent(json);
        }
    }

    @Override // com.mapbox.maps.module.MapTelemetry
    public void onPerformanceEvent(@Nullable Bundle data) {
        if (shouldSendEvents()) {
            MapEventFactory mapEventFactory = MapEventFactory.INSTANCE;
            PhoneState phoneState = new PhoneState(this.appContext);
            String string = UUID.randomUUID().toString();
            Intrinsics.i(string, "randomUUID().toString()");
            if (data == null) {
                data = new Bundle();
            }
            String json = new Gson().toJson(mapEventFactory.buildPerformanceEvent(phoneState, string, data));
            Intrinsics.i(json, "Gson().toJson(performanceEvent)");
            sendEvent(json);
        }
    }

    @Override // com.mapbox.maps.module.MapTelemetry
    @Deprecated(message = "setDebugLoggingEnabled has been deprecated and will do no operations")
    public void setDebugLoggingEnabled(boolean debugLoggingEnabled) {
    }

    @Override // com.mapbox.maps.module.MapTelemetry
    @Deprecated(message = "setSessionIdRotationInterval has been deprecated and will do no operations")
    public boolean setSessionIdRotationInterval(int interval) {
        return false;
    }

    @Override // com.mapbox.maps.module.MapTelemetry
    public void setUserTelemetryRequestState(boolean enabled) {
        enableTelemetryCollection(enabled);
    }

    @VisibleForTesting(otherwise = 2)
    public MapTelemetryImpl(@NotNull Context appContext, @NotNull String accessToken, @NotNull EventsServiceInterface eventsService, @NotNull TelemetryService telemetryService, @NotNull EventsServerOptions eventsServerOptions) {
        Intrinsics.j(appContext, "appContext");
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(eventsService, "eventsService");
        Intrinsics.j(telemetryService, "telemetryService");
        Intrinsics.j(eventsServerOptions, "eventsServerOptions");
        this.appContext = appContext;
        this.accessToken = accessToken;
        this.eventsService = eventsService;
        this.telemetryService = telemetryService;
        this.eventsServiceOptions = eventsServerOptions;
    }
}
