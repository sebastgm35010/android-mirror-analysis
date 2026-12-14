package com.mapbox.navigation.ui.speedlimit.model;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.base.speed.model.SpeedLimitSign;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\"B9\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0006\u0010\u001e\u001a\u00020\u001fJ\b\u0010 \u001a\u00020!H\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006#"}, d2 = {"Lcom/mapbox/navigation/ui/speedlimit/model/MapboxSpeedInfoOptions;", "", "showUnit", "", "showLegend", "speedInfoStyle", "Lcom/mapbox/navigation/ui/speedlimit/model/SpeedInfoStyle;", "showSpeedWhenUnavailable", "renderWithSpeedSign", "Lcom/mapbox/navigation/base/speed/model/SpeedLimitSign;", "currentSpeedDirection", "Lcom/mapbox/navigation/ui/speedlimit/model/CurrentSpeedDirection;", "(ZZLcom/mapbox/navigation/ui/speedlimit/model/SpeedInfoStyle;ZLcom/mapbox/navigation/base/speed/model/SpeedLimitSign;Lcom/mapbox/navigation/ui/speedlimit/model/CurrentSpeedDirection;)V", "getCurrentSpeedDirection", "()Lcom/mapbox/navigation/ui/speedlimit/model/CurrentSpeedDirection;", "getRenderWithSpeedSign$annotations", "()V", "getRenderWithSpeedSign", "()Lcom/mapbox/navigation/base/speed/model/SpeedLimitSign;", "getShowLegend", "()Z", "getShowSpeedWhenUnavailable$annotations", "getShowSpeedWhenUnavailable", "getShowUnit", "getSpeedInfoStyle", "()Lcom/mapbox/navigation/ui/speedlimit/model/SpeedInfoStyle;", "equals", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/ui/speedlimit/model/MapboxSpeedInfoOptions$Builder;", "toString", "", "Builder", "libnavui-speedlimit_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxSpeedInfoOptions {

    @NotNull
    private final CurrentSpeedDirection currentSpeedDirection;

    @Nullable
    private final SpeedLimitSign renderWithSpeedSign;
    private final boolean showLegend;
    private final boolean showSpeedWhenUnavailable;
    private final boolean showUnit;

    @NotNull
    private final SpeedInfoStyle speedInfoStyle;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u0012\u0010\u0005\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0007J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\bJ\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/ui/speedlimit/model/MapboxSpeedInfoOptions$Builder;", "", "()V", "currentSpeedDirection", "Lcom/mapbox/navigation/ui/speedlimit/model/CurrentSpeedDirection;", "renderWithSpeedSign", "Lcom/mapbox/navigation/base/speed/model/SpeedLimitSign;", "showLegend", "", "showSpeedWhenUnavailable", "showUnit", "speedInfoStyle", "Lcom/mapbox/navigation/ui/speedlimit/model/SpeedInfoStyle;", "build", "Lcom/mapbox/navigation/ui/speedlimit/model/MapboxSpeedInfoOptions;", "libnavui-speedlimit_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @Nullable
        private SpeedLimitSign renderWithSpeedSign;
        private boolean showLegend;
        private boolean showSpeedWhenUnavailable;
        private boolean showUnit = true;

        @NotNull
        private SpeedInfoStyle speedInfoStyle = new SpeedInfoStyle();

        @NotNull
        private CurrentSpeedDirection currentSpeedDirection = CurrentSpeedDirection.BOTTOM;

        @NotNull
        public final MapboxSpeedInfoOptions build() {
            return new MapboxSpeedInfoOptions(this.showUnit, this.showLegend, this.speedInfoStyle, this.showSpeedWhenUnavailable, this.renderWithSpeedSign, this.currentSpeedDirection, null);
        }

        @NotNull
        public final Builder currentSpeedDirection(@NotNull CurrentSpeedDirection currentSpeedDirection) {
            Intrinsics.j(currentSpeedDirection, "currentSpeedDirection");
            this.currentSpeedDirection = currentSpeedDirection;
            return this;
        }

        @ExperimentalPreviewMapboxNavigationAPI
        @NotNull
        public final Builder renderWithSpeedSign(@Nullable SpeedLimitSign renderWithSpeedSign) {
            this.renderWithSpeedSign = renderWithSpeedSign;
            return this;
        }

        @NotNull
        public final Builder showLegend(boolean showLegend) {
            this.showLegend = showLegend;
            return this;
        }

        @ExperimentalPreviewMapboxNavigationAPI
        @NotNull
        public final Builder showSpeedWhenUnavailable(boolean showSpeedWhenUnavailable) {
            this.showSpeedWhenUnavailable = showSpeedWhenUnavailable;
            return this;
        }

        @NotNull
        public final Builder showUnit(boolean showUnit) {
            this.showUnit = showUnit;
            return this;
        }

        @NotNull
        public final Builder speedInfoStyle(@NotNull SpeedInfoStyle speedInfoStyle) {
            Intrinsics.j(speedInfoStyle, "speedInfoStyle");
            this.speedInfoStyle = speedInfoStyle;
            return this;
        }
    }

    public /* synthetic */ MapboxSpeedInfoOptions(boolean z6, boolean z7, SpeedInfoStyle speedInfoStyle, boolean z8, SpeedLimitSign speedLimitSign, CurrentSpeedDirection currentSpeedDirection, DefaultConstructorMarker defaultConstructorMarker) {
        this(z6, z7, speedInfoStyle, z8, speedLimitSign, currentSpeedDirection);
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public static /* synthetic */ void getRenderWithSpeedSign$annotations() {
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public static /* synthetic */ void getShowSpeedWhenUnavailable$annotations() {
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(MapboxSpeedInfoOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.speedlimit.model.MapboxSpeedInfoOptions");
        }
        MapboxSpeedInfoOptions mapboxSpeedInfoOptions = (MapboxSpeedInfoOptions) other;
        return this.showUnit == mapboxSpeedInfoOptions.showUnit && this.showLegend == mapboxSpeedInfoOptions.showLegend && Intrinsics.e(this.speedInfoStyle, mapboxSpeedInfoOptions.speedInfoStyle) && this.showSpeedWhenUnavailable == mapboxSpeedInfoOptions.showSpeedWhenUnavailable && this.renderWithSpeedSign == mapboxSpeedInfoOptions.renderWithSpeedSign && this.currentSpeedDirection == mapboxSpeedInfoOptions.currentSpeedDirection;
    }

    @NotNull
    public final CurrentSpeedDirection getCurrentSpeedDirection() {
        return this.currentSpeedDirection;
    }

    @Nullable
    public final SpeedLimitSign getRenderWithSpeedSign() {
        return this.renderWithSpeedSign;
    }

    public final boolean getShowLegend() {
        return this.showLegend;
    }

    public final boolean getShowSpeedWhenUnavailable() {
        return this.showSpeedWhenUnavailable;
    }

    public final boolean getShowUnit() {
        return this.showUnit;
    }

    @NotNull
    public final SpeedInfoStyle getSpeedInfoStyle() {
        return this.speedInfoStyle;
    }

    public int hashCode() {
        int iHashCode = ((((((Boolean.hashCode(this.showUnit) * 31) + Boolean.hashCode(this.showLegend)) * 31) + this.speedInfoStyle.hashCode()) * 31) + Boolean.hashCode(this.showSpeedWhenUnavailable)) * 31;
        SpeedLimitSign speedLimitSign = this.renderWithSpeedSign;
        return ((iHashCode + (speedLimitSign != null ? speedLimitSign.hashCode() : 0)) * 31) + this.currentSpeedDirection.hashCode();
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder().showUnit(this.showUnit).showLegend(this.showLegend).speedInfoStyle(this.speedInfoStyle).showSpeedWhenUnavailable(this.showSpeedWhenUnavailable).renderWithSpeedSign(this.renderWithSpeedSign).currentSpeedDirection(this.currentSpeedDirection);
    }

    @NotNull
    public String toString() {
        return "MapboxSpeedInfoOptions(showUnit=" + this.showUnit + ", showLegend=" + this.showLegend + ", speedInfoStyle=" + this.speedInfoStyle + ", showSpeedWhenUnavailable=" + this.showSpeedWhenUnavailable + ", renderWithSpeedSign=" + this.renderWithSpeedSign + ", currentSpeedDirection=" + this.currentSpeedDirection + ')';
    }

    private MapboxSpeedInfoOptions(boolean z6, boolean z7, SpeedInfoStyle speedInfoStyle, boolean z8, SpeedLimitSign speedLimitSign, CurrentSpeedDirection currentSpeedDirection) {
        this.showUnit = z6;
        this.showLegend = z7;
        this.speedInfoStyle = speedInfoStyle;
        this.showSpeedWhenUnavailable = z8;
        this.renderWithSpeedSign = speedLimitSign;
        this.currentSpeedDirection = currentSpeedDirection;
    }
}
