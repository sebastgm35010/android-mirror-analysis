package com.mapbox.navigation.ui.maneuver.model;

import androidx.annotation.DrawableRes;
import com.mapbox.navigation.ui.maneuver.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0013\u0014B?\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\u0006¢\u0006\u0002\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011\u0082\u0001\u0002\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/MapboxExitProperties;", "", "shouldFallbackWithText", "", "shouldFallbackWithDrawable", "exitBackground", "", "fallbackDrawable", "exitLeftDrawable", "exitRightDrawable", "(ZZIIII)V", "getExitBackground", "()I", "getExitLeftDrawable", "getExitRightDrawable", "getFallbackDrawable", "getShouldFallbackWithDrawable", "()Z", "getShouldFallbackWithText", "PropertiesMutcd", "PropertiesVienna", "Lcom/mapbox/navigation/ui/maneuver/model/MapboxExitProperties$PropertiesMutcd;", "Lcom/mapbox/navigation/ui/maneuver/model/MapboxExitProperties$PropertiesVienna;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class MapboxExitProperties {
    private final int exitBackground;
    private final int exitLeftDrawable;
    private final int exitRightDrawable;
    private final int fallbackDrawable;
    private final boolean shouldFallbackWithDrawable;
    private final boolean shouldFallbackWithText;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\b\u001a\u00020\u0006\u0012\b\b\u0003\u0010\t\u001a\u00020\u0006¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/MapboxExitProperties$PropertiesMutcd;", "Lcom/mapbox/navigation/ui/maneuver/model/MapboxExitProperties;", "shouldFallbackWithText", "", "shouldFallbackWithDrawable", "exitBackground", "", "fallbackDrawable", "exitLeftDrawable", "exitRightDrawable", "(ZZIIII)V", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class PropertiesMutcd extends MapboxExitProperties {
        public PropertiesMutcd() {
            this(false, false, 0, 0, 0, 0, 63, null);
        }

        public /* synthetic */ PropertiesMutcd(boolean z6, boolean z7, int i7, int i8, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? false : z6, (i11 & 2) != 0 ? true : z7, (i11 & 4) != 0 ? R.drawable.mapbox_exit_board_background : i7, (i11 & 8) != 0 ? R.drawable.mapbox_ic_exit_arrow_right_mutcd : i8, (i11 & 16) != 0 ? R.drawable.mapbox_ic_exit_arrow_left_mutcd : i9, (i11 & 32) != 0 ? R.drawable.mapbox_ic_exit_arrow_right_mutcd : i10);
        }

        public PropertiesMutcd(boolean z6, boolean z7, @DrawableRes int i7, @DrawableRes int i8, @DrawableRes int i9, @DrawableRes int i10) {
            super(z6, z7, i7, i8, i9, i10, null);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\b\u001a\u00020\u0006\u0012\b\b\u0003\u0010\t\u001a\u00020\u0006¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/MapboxExitProperties$PropertiesVienna;", "Lcom/mapbox/navigation/ui/maneuver/model/MapboxExitProperties;", "shouldFallbackWithText", "", "shouldFallbackWithDrawable", "exitBackground", "", "fallbackDrawable", "exitLeftDrawable", "exitRightDrawable", "(ZZIIII)V", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class PropertiesVienna extends MapboxExitProperties {
        public PropertiesVienna() {
            this(false, false, 0, 0, 0, 0, 63, null);
        }

        public /* synthetic */ PropertiesVienna(boolean z6, boolean z7, int i7, int i8, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? false : z6, (i11 & 2) != 0 ? true : z7, (i11 & 4) != 0 ? R.drawable.mapbox_exit_board_background : i7, (i11 & 8) != 0 ? R.drawable.mapbox_ic_exit_arrow_left_vienna : i8, (i11 & 16) != 0 ? R.drawable.mapbox_ic_exit_arrow_left_vienna : i9, (i11 & 32) != 0 ? R.drawable.mapbox_ic_exit_arrow_right_vienna : i10);
        }

        public PropertiesVienna(boolean z6, boolean z7, @DrawableRes int i7, @DrawableRes int i8, @DrawableRes int i9, @DrawableRes int i10) {
            super(z6, z7, i7, i8, i9, i10, null);
        }
    }

    public /* synthetic */ MapboxExitProperties(boolean z6, boolean z7, int i7, int i8, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z6, z7, i7, i8, i9, i10);
    }

    public final int getExitBackground() {
        return this.exitBackground;
    }

    public final int getExitLeftDrawable() {
        return this.exitLeftDrawable;
    }

    public final int getExitRightDrawable() {
        return this.exitRightDrawable;
    }

    public final int getFallbackDrawable() {
        return this.fallbackDrawable;
    }

    public final boolean getShouldFallbackWithDrawable() {
        return this.shouldFallbackWithDrawable;
    }

    public final boolean getShouldFallbackWithText() {
        return this.shouldFallbackWithText;
    }

    private MapboxExitProperties(boolean z6, boolean z7, @DrawableRes int i7, @DrawableRes int i8, @DrawableRes int i9, @DrawableRes int i10) {
        this.shouldFallbackWithText = z6;
        this.shouldFallbackWithDrawable = z7;
        this.exitBackground = i7;
        this.fallbackDrawable = i8;
        this.exitLeftDrawable = i9;
        this.exitRightDrawable = i10;
    }
}
