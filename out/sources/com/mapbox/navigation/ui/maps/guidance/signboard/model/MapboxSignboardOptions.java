package com.mapbox.navigation.ui.maps.guidance.signboard.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0012B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/signboard/model/MapboxSignboardOptions;", "", "cssStyles", "", "desiredSignboardWidth", "", "(Ljava/lang/String;I)V", "getCssStyles", "()Ljava/lang/String;", "getDesiredSignboardWidth", "()I", "equals", "", "other", "hashCode", "toBuilder", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/model/MapboxSignboardOptions$Builder;", "toString", "Builder", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxSignboardOptions {

    @NotNull
    private final String cssStyles;
    private final int desiredSignboardWidth;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/signboard/model/MapboxSignboardOptions$Builder;", "", "()V", "cssStyles", "", "desiredSignboardWidth", "", "build", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/model/MapboxSignboardOptions;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @NotNull
        private String cssStyles = "text { font-family: Arial, Helvetica, sans-serif; font-size: 0.8em }";
        private int desiredSignboardWidth = 600;

        @NotNull
        public final MapboxSignboardOptions build() {
            return new MapboxSignboardOptions(this.cssStyles, this.desiredSignboardWidth, null);
        }

        @NotNull
        public final Builder cssStyles(@NotNull String cssStyles) {
            Intrinsics.j(cssStyles, "cssStyles");
            this.cssStyles = cssStyles;
            return this;
        }

        @NotNull
        public final Builder desiredSignboardWidth(int desiredSignboardWidth) {
            this.desiredSignboardWidth = desiredSignboardWidth;
            return this;
        }
    }

    public /* synthetic */ MapboxSignboardOptions(String str, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i7);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(MapboxSignboardOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maps.guidance.signboard.model.MapboxSignboardOptions");
        }
        MapboxSignboardOptions mapboxSignboardOptions = (MapboxSignboardOptions) other;
        return Intrinsics.e(this.cssStyles, mapboxSignboardOptions.cssStyles) && this.desiredSignboardWidth == mapboxSignboardOptions.desiredSignboardWidth;
    }

    @NotNull
    public final String getCssStyles() {
        return this.cssStyles;
    }

    public final int getDesiredSignboardWidth() {
        return this.desiredSignboardWidth;
    }

    public int hashCode() {
        return Integer.hashCode((this.cssStyles.hashCode() * 31) + Integer.hashCode(this.desiredSignboardWidth));
    }

    @NotNull
    public final Builder toBuilder() {
        Builder builder = new Builder();
        builder.cssStyles(getCssStyles());
        builder.desiredSignboardWidth(getDesiredSignboardWidth());
        return builder;
    }

    @NotNull
    public String toString() {
        return "MapboxSignboardOptions(cssStyles=" + this.cssStyles + ", desiredSignboardWidth=" + this.desiredSignboardWidth + ')';
    }

    private MapboxSignboardOptions(String str, int i7) {
        this.cssStyles = str;
        this.desiredSignboardWidth = i7;
    }
}
