package com.mapbox.navigation.core.trip.session;

import androidx.exifinterface.media.ExifInterface;
import com.mapbox.navigation.core.internal.HistoryRecordingSessionState;
import com.mapbox.navigation.core.telemetry.NavTelemetryUtilsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006JY\u0010\n\u001a\u0002H\u000b\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002H\u000b0\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002H\u000b0\u000fH\u0002¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/core/trip/session/NavigationSessionUtils;", "", "()V", "getNewHistoryRecordingSessionState", "Lcom/mapbox/navigation/core/internal/HistoryRecordingSessionState;", "isDriving", "", "hasRoutes", "getNewNavigationSessionState", "Lcom/mapbox/navigation/core/trip/session/NavigationSessionState;", "getNewState", ExifInterface.GPS_DIRECTION_TRUE, "idleProvider", "Lkotlin/Function0;", "freeDriveProvider", "Lkotlin/Function1;", "", "activeGuidanceProvider", "(ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "tripSessionState", "Lcom/mapbox/navigation/core/trip/session/TripSessionState;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NavigationSessionUtils {

    @NotNull
    public static final NavigationSessionUtils INSTANCE = new NavigationSessionUtils();

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TripSessionState.values().length];
            iArr[TripSessionState.STARTED.ordinal()] = 1;
            iArr[TripSessionState.STOPPED.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private NavigationSessionUtils() {
    }

    private final <T> T getNewState(boolean isDriving, boolean hasRoutes, Function0<? extends T> idleProvider, Function1<? super String, ? extends T> freeDriveProvider, Function1<? super String, ? extends T> activeGuidanceProvider) {
        if (hasRoutes && isDriving) {
            return (T) activeGuidanceProvider.invoke(NavTelemetryUtilsKt.navObtainUniversalSessionId());
        }
        return isDriving ? (T) freeDriveProvider.invoke(NavTelemetryUtilsKt.navObtainUniversalSessionId()) : (T) idleProvider.invoke();
    }

    @NotNull
    public final HistoryRecordingSessionState getNewHistoryRecordingSessionState(boolean isDriving, boolean hasRoutes) {
        return (HistoryRecordingSessionState) getNewState(isDriving, hasRoutes, new Function0<HistoryRecordingSessionState>() { // from class: com.mapbox.navigation.core.trip.session.NavigationSessionUtils.getNewHistoryRecordingSessionState.1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final HistoryRecordingSessionState invoke() {
                return HistoryRecordingSessionState.Idle.INSTANCE;
            }
        }, new Function1<String, HistoryRecordingSessionState>() { // from class: com.mapbox.navigation.core.trip.session.NavigationSessionUtils.getNewHistoryRecordingSessionState.2
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final HistoryRecordingSessionState invoke(@NotNull String it) {
                Intrinsics.j(it, "it");
                return new HistoryRecordingSessionState.FreeDrive(it);
            }
        }, new Function1<String, HistoryRecordingSessionState>() { // from class: com.mapbox.navigation.core.trip.session.NavigationSessionUtils.getNewHistoryRecordingSessionState.3
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final HistoryRecordingSessionState invoke(@NotNull String it) {
                Intrinsics.j(it, "it");
                return new HistoryRecordingSessionState.ActiveGuidance(it);
            }
        });
    }

    @NotNull
    public final NavigationSessionState getNewNavigationSessionState(boolean isDriving, boolean hasRoutes) {
        return (NavigationSessionState) getNewState(isDriving, hasRoutes, new Function0<NavigationSessionState>() { // from class: com.mapbox.navigation.core.trip.session.NavigationSessionUtils.getNewNavigationSessionState.1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final NavigationSessionState invoke() {
                return NavigationSessionState.Idle.INSTANCE;
            }
        }, new Function1<String, NavigationSessionState>() { // from class: com.mapbox.navigation.core.trip.session.NavigationSessionUtils.getNewNavigationSessionState.2
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final NavigationSessionState invoke(@NotNull String it) {
                Intrinsics.j(it, "it");
                return new NavigationSessionState.FreeDrive(it);
            }
        }, new Function1<String, NavigationSessionState>() { // from class: com.mapbox.navigation.core.trip.session.NavigationSessionUtils.getNewNavigationSessionState.3
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final NavigationSessionState invoke(@NotNull String it) {
                Intrinsics.j(it, "it");
                return new NavigationSessionState.ActiveGuidance(it);
            }
        });
    }

    public final boolean isDriving(@NotNull TripSessionState tripSessionState) {
        Intrinsics.j(tripSessionState, "tripSessionState");
        int i7 = WhenMappings.$EnumSwitchMapping$0[tripSessionState.ordinal()];
        if (i7 == 1) {
            return true;
        }
        if (i7 == 2) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }
}
