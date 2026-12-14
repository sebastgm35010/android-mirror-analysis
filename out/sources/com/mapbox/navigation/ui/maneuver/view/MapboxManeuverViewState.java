package com.mapbox.navigation.ui.maneuver.view;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/view/MapboxManeuverViewState;", "", "()V", "COLLAPSED", "EXPANDED", "Lcom/mapbox/navigation/ui/maneuver/view/MapboxManeuverViewState$EXPANDED;", "Lcom/mapbox/navigation/ui/maneuver/view/MapboxManeuverViewState$COLLAPSED;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class MapboxManeuverViewState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/view/MapboxManeuverViewState$COLLAPSED;", "Lcom/mapbox/navigation/ui/maneuver/view/MapboxManeuverViewState;", "()V", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class COLLAPSED extends MapboxManeuverViewState {

        @NotNull
        public static final COLLAPSED INSTANCE = new COLLAPSED();

        private COLLAPSED() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/view/MapboxManeuverViewState$EXPANDED;", "Lcom/mapbox/navigation/ui/maneuver/view/MapboxManeuverViewState;", "()V", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class EXPANDED extends MapboxManeuverViewState {

        @NotNull
        public static final EXPANDED INSTANCE = new EXPANDED();

        private EXPANDED() {
            super(null);
        }
    }

    public /* synthetic */ MapboxManeuverViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MapboxManeuverViewState() {
    }
}
