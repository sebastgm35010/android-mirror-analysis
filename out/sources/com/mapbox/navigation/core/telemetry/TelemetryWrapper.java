package com.mapbox.navigation.core.telemetry;

import android.content.Context;
import androidx.annotation.UiThread;
import com.mapbox.common.LoggingLevel;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.base.options.NavigationOptions;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.internal.telemetry.CustomEvent;
import com.mapbox.navigation.core.internal.telemetry.UserFeedbackCallback;
import com.mapbox.navigation.core.telemetry.events.FeedbackEvent;
import com.mapbox.navigation.core.telemetry.events.FeedbackMetadata;
import com.mapbox.navigation.core.telemetry.events.FeedbackMetadataWrapper;
import com.mapbox.navigation.metrics.MapboxMetricsReporter;
import com.mapbox.navigation.metrics.internal.TelemetryUtilsDelegate;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.LoggingLevelUtilKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\u000eJ\u001e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010\u0010\u001a\u00020\u000eH\u0002J \u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\f2\b\b\u0001\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\fJS\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f2\b\b\u0001\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0007¢\u0006\u0002\u0010 J\n\u0010!\u001a\u0004\u0018\u00010\"H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/TelemetryWrapper;", "", "()V", "isWrapperInitialized", "", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "navigationOptions", "Lcom/mapbox/navigation/base/options/NavigationOptions;", "sdkTelemetry", "Lcom/mapbox/navigation/core/telemetry/SdkTelemetry;", "userAgent", "", "destroy", "", "initialize", "initializeSdkTelemetry", "postCustomEvent", "payload", "customEventType", "customEventVersion", "postUserFeedback", "feedbackType", "description", "feedbackSource", "screenshot", "feedbackSubType", "", "feedbackMetadata", "Lcom/mapbox/navigation/core/telemetry/events/FeedbackMetadata;", "userFeedbackCallback", "Lcom/mapbox/navigation/core/internal/telemetry/UserFeedbackCallback;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Lcom/mapbox/navigation/core/telemetry/events/FeedbackMetadata;Lcom/mapbox/navigation/core/internal/telemetry/UserFeedbackCallback;)V", "provideFeedbackMetadataWrapper", "Lcom/mapbox/navigation/core/telemetry/events/FeedbackMetadataWrapper;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class TelemetryWrapper {
    private boolean isWrapperInitialized;
    private MapboxNavigation mapboxNavigation;
    private NavigationOptions navigationOptions;

    @NotNull
    private SdkTelemetry sdkTelemetry = SdkTelemetry.INSTANCE.getEMPTY();
    private String userAgent;

    private final void initializeSdkTelemetry() {
        MapboxNavigation mapboxNavigation;
        NavigationOptions navigationOptions;
        NavigationOptions navigationOptions2 = this.navigationOptions;
        if (navigationOptions2 == null) {
            Intrinsics.B("navigationOptions");
            navigationOptions2 = null;
        }
        String accessToken = navigationOptions2.getAccessToken();
        if (accessToken == null) {
            return;
        }
        LoggerProviderKt.logD("MapboxMetricsReporter.init from MapboxNavigation main", MapboxNavigationTelemetry.LOG_CATEGORY);
        NavigationOptions navigationOptions3 = this.navigationOptions;
        if (navigationOptions3 == null) {
            Intrinsics.B("navigationOptions");
            navigationOptions3 = null;
        }
        Context applicationContext = navigationOptions3.getApplicationContext();
        String str = this.userAgent;
        if (str == null) {
            Intrinsics.B("userAgent");
            str = null;
        }
        MapboxMetricsReporter.init(applicationContext, accessToken, str);
        MapboxNavigationTelemetry mapboxNavigationTelemetry = MapboxNavigationTelemetry.INSTANCE;
        MapboxNavigation mapboxNavigation2 = this.mapboxNavigation;
        if (mapboxNavigation2 == null) {
            Intrinsics.B("mapboxNavigation");
            mapboxNavigation = null;
        } else {
            mapboxNavigation = mapboxNavigation2;
        }
        NavigationOptions navigationOptions4 = this.navigationOptions;
        if (navigationOptions4 == null) {
            Intrinsics.B("navigationOptions");
            navigationOptions = null;
        } else {
            navigationOptions = navigationOptions4;
        }
        MapboxNavigationTelemetry.initialize$default(mapboxNavigationTelemetry, mapboxNavigation, navigationOptions, MapboxMetricsReporter.INSTANCE, null, 8, null);
        this.sdkTelemetry = mapboxNavigationTelemetry;
    }

    public final void destroy() {
        MapboxNavigation mapboxNavigation = null;
        if (!this.isWrapperInitialized && LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.WARNING)) {
            LoggerProviderKt.logW("Initialize object first".toString(), (String) null);
        }
        if (this.isWrapperInitialized) {
            this.isWrapperInitialized = false;
            SdkTelemetry sdkTelemetry = this.sdkTelemetry;
            MapboxNavigation mapboxNavigation2 = this.mapboxNavigation;
            if (mapboxNavigation2 == null) {
                Intrinsics.B("mapboxNavigation");
            } else {
                mapboxNavigation = mapboxNavigation2;
            }
            sdkTelemetry.destroy(mapboxNavigation);
            this.sdkTelemetry = SdkTelemetry.INSTANCE.getEMPTY();
        }
    }

    public final void initialize(@NotNull MapboxNavigation mapboxNavigation, @NotNull NavigationOptions navigationOptions, @NotNull String userAgent) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        Intrinsics.j(navigationOptions, "navigationOptions");
        Intrinsics.j(userAgent, "userAgent");
        if (!(!this.isWrapperInitialized) && LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.WARNING)) {
            LoggerProviderKt.logW("Already initialized".toString(), (String) null);
        }
        if (this.isWrapperInitialized) {
            return;
        }
        this.isWrapperInitialized = true;
        this.mapboxNavigation = mapboxNavigation;
        this.navigationOptions = navigationOptions;
        this.userAgent = userAgent;
        if (TelemetryUtilsDelegate.INSTANCE.getEventsCollectionState()) {
            initializeSdkTelemetry();
        }
    }

    public final void postCustomEvent(@NotNull String payload, @CustomEvent.Type @NotNull String customEventType, @NotNull String customEventVersion) {
        Intrinsics.j(payload, "payload");
        Intrinsics.j(customEventType, "customEventType");
        Intrinsics.j(customEventVersion, "customEventVersion");
        this.sdkTelemetry.postCustomEvent(payload, customEventType, customEventVersion);
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public final void postUserFeedback(@NotNull String feedbackType, @NotNull String description, @FeedbackEvent.Source @NotNull String feedbackSource, @NotNull String screenshot, @Nullable String[] feedbackSubType, @Nullable FeedbackMetadata feedbackMetadata, @Nullable UserFeedbackCallback userFeedbackCallback) {
        Intrinsics.j(feedbackType, "feedbackType");
        Intrinsics.j(description, "description");
        Intrinsics.j(feedbackSource, "feedbackSource");
        Intrinsics.j(screenshot, "screenshot");
        this.sdkTelemetry.postUserFeedback(feedbackType, description, feedbackSource, screenshot, feedbackSubType, feedbackMetadata, userFeedbackCallback);
    }

    @ExperimentalPreviewMapboxNavigationAPI
    @Nullable
    public final FeedbackMetadataWrapper provideFeedbackMetadataWrapper() {
        return this.sdkTelemetry.provideFeedbackMetadataWrapper();
    }
}
