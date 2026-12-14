package com.mapbox.navigation.core.telemetry;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.internal.telemetry.CustomEvent;
import com.mapbox.navigation.core.internal.telemetry.UserFeedbackCallback;
import com.mapbox.navigation.core.telemetry.events.FeedbackEvent;
import com.mapbox.navigation.core.telemetry.events.FeedbackMetadata;
import com.mapbox.navigation.core.telemetry.events.FeedbackMetadataWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\"\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH&JU\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\b\b\u0001\u0010\u000e\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H'¢\u0006\u0002\u0010\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0018H'¨\u0006\u001a"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/SdkTelemetry;", "", "destroy", "", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "postCustomEvent", "payload", "", "customEventType", "customEventVersion", "postUserFeedback", "feedbackType", "description", "feedbackSource", "screenshot", "feedbackSubType", "", "feedbackMetadata", "Lcom/mapbox/navigation/core/telemetry/events/FeedbackMetadata;", "userFeedbackCallback", "Lcom/mapbox/navigation/core/internal/telemetry/UserFeedbackCallback;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Lcom/mapbox/navigation/core/telemetry/events/FeedbackMetadata;Lcom/mapbox/navigation/core/internal/telemetry/UserFeedbackCallback;)V", "provideFeedbackMetadataWrapper", "Lcom/mapbox/navigation/core/telemetry/events/FeedbackMetadataWrapper;", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface SdkTelemetry {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/SdkTelemetry$Companion;", "", "()V", "EMPTY", "Lcom/mapbox/navigation/core/telemetry/SdkTelemetry;", "getEMPTY", "()Lcom/mapbox/navigation/core/telemetry/SdkTelemetry;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final SdkTelemetry EMPTY = new SdkTelemetry() { // from class: com.mapbox.navigation.core.telemetry.SdkTelemetry$Companion$EMPTY$1
            @Override // com.mapbox.navigation.core.telemetry.SdkTelemetry
            public void destroy(@NotNull MapboxNavigation mapboxNavigation) {
                Intrinsics.j(mapboxNavigation, "mapboxNavigation");
            }

            @Override // com.mapbox.navigation.core.telemetry.SdkTelemetry
            public void postCustomEvent(@NotNull String payload, @NotNull String customEventType, @NotNull String customEventVersion) {
                Intrinsics.j(payload, "payload");
                Intrinsics.j(customEventType, "customEventType");
                Intrinsics.j(customEventVersion, "customEventVersion");
            }

            @Override // com.mapbox.navigation.core.telemetry.SdkTelemetry
            @ExperimentalPreviewMapboxNavigationAPI
            public void postUserFeedback(@NotNull String feedbackType, @NotNull String description, @NotNull String feedbackSource, @Nullable String screenshot, @Nullable String[] feedbackSubType, @Nullable FeedbackMetadata feedbackMetadata, @Nullable UserFeedbackCallback userFeedbackCallback) {
                Intrinsics.j(feedbackType, "feedbackType");
                Intrinsics.j(description, "description");
                Intrinsics.j(feedbackSource, "feedbackSource");
            }

            @Override // com.mapbox.navigation.core.telemetry.SdkTelemetry
            @ExperimentalPreviewMapboxNavigationAPI
            @Nullable
            public FeedbackMetadataWrapper provideFeedbackMetadataWrapper() {
                return null;
            }
        };

        private Companion() {
        }

        @NotNull
        public final SdkTelemetry getEMPTY() {
            return EMPTY;
        }
    }

    void destroy(@NotNull MapboxNavigation mapboxNavigation);

    void postCustomEvent(@NotNull String payload, @CustomEvent.Type @NotNull String customEventType, @NotNull String customEventVersion);

    @ExperimentalPreviewMapboxNavigationAPI
    void postUserFeedback(@NotNull String feedbackType, @NotNull String description, @FeedbackEvent.Source @NotNull String feedbackSource, @Nullable String screenshot, @Nullable String[] feedbackSubType, @Nullable FeedbackMetadata feedbackMetadata, @Nullable UserFeedbackCallback userFeedbackCallback);

    @ExperimentalPreviewMapboxNavigationAPI
    @Nullable
    FeedbackMetadataWrapper provideFeedbackMetadataWrapper();
}
