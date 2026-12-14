package com.mapbox.navigation.ui.maneuver.model;

import androidx.annotation.StyleRes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B!\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/ManeuverExitOptions;", "", "textAppearance", "", "mutcdExitProperties", "Lcom/mapbox/navigation/ui/maneuver/model/MapboxExitProperties$PropertiesMutcd;", "viennaExitProperties", "Lcom/mapbox/navigation/ui/maneuver/model/MapboxExitProperties$PropertiesVienna;", "(ILcom/mapbox/navigation/ui/maneuver/model/MapboxExitProperties$PropertiesMutcd;Lcom/mapbox/navigation/ui/maneuver/model/MapboxExitProperties$PropertiesVienna;)V", "getMutcdExitProperties", "()Lcom/mapbox/navigation/ui/maneuver/model/MapboxExitProperties$PropertiesMutcd;", "getTextAppearance", "()I", "getViennaExitProperties", "()Lcom/mapbox/navigation/ui/maneuver/model/MapboxExitProperties$PropertiesVienna;", "equals", "", "other", "hashCode", "toBuilder", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverExitOptions$Builder;", "toString", "", "Builder", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ManeuverExitOptions {

    @NotNull
    private final MapboxExitProperties.PropertiesMutcd mutcdExitProperties;
    private final int textAppearance;

    @NotNull
    private final MapboxExitProperties.PropertiesVienna viennaExitProperties;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u0010\u0010\u0005\u001a\u00020\u00002\b\b\u0001\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/ManeuverExitOptions$Builder;", "", "()V", "mutcdExitProperties", "Lcom/mapbox/navigation/ui/maneuver/model/MapboxExitProperties$PropertiesMutcd;", "textAppearance", "", "viennaExitProperties", "Lcom/mapbox/navigation/ui/maneuver/model/MapboxExitProperties$PropertiesVienna;", "build", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverExitOptions;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {
        private int textAppearance;

        @NotNull
        private MapboxExitProperties.PropertiesMutcd mutcdExitProperties = new MapboxExitProperties.PropertiesMutcd(false, false, 0, 0, 0, 0, 63, null);

        @NotNull
        private MapboxExitProperties.PropertiesVienna viennaExitProperties = new MapboxExitProperties.PropertiesVienna(false, false, 0, 0, 0, 0, 63, null);

        @NotNull
        public final ManeuverExitOptions build() {
            return new ManeuverExitOptions(this.textAppearance, this.mutcdExitProperties, this.viennaExitProperties, null);
        }

        @NotNull
        public final Builder mutcdExitProperties(@NotNull MapboxExitProperties.PropertiesMutcd mutcdExitProperties) {
            Intrinsics.j(mutcdExitProperties, "mutcdExitProperties");
            this.mutcdExitProperties = mutcdExitProperties;
            return this;
        }

        @NotNull
        public final Builder textAppearance(@StyleRes int textAppearance) {
            this.textAppearance = textAppearance;
            return this;
        }

        @NotNull
        public final Builder viennaExitProperties(@NotNull MapboxExitProperties.PropertiesVienna viennaExitProperties) {
            Intrinsics.j(viennaExitProperties, "viennaExitProperties");
            this.viennaExitProperties = viennaExitProperties;
            return this;
        }
    }

    public /* synthetic */ ManeuverExitOptions(int i7, MapboxExitProperties.PropertiesMutcd propertiesMutcd, MapboxExitProperties.PropertiesVienna propertiesVienna, DefaultConstructorMarker defaultConstructorMarker) {
        this(i7, propertiesMutcd, propertiesVienna);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(ManeuverExitOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maneuver.model.ManeuverExitOptions");
        }
        ManeuverExitOptions maneuverExitOptions = (ManeuverExitOptions) other;
        return this.textAppearance == maneuverExitOptions.textAppearance && Intrinsics.e(this.mutcdExitProperties, maneuverExitOptions.mutcdExitProperties) && Intrinsics.e(this.viennaExitProperties, maneuverExitOptions.viennaExitProperties);
    }

    @NotNull
    public final MapboxExitProperties.PropertiesMutcd getMutcdExitProperties() {
        return this.mutcdExitProperties;
    }

    public final int getTextAppearance() {
        return this.textAppearance;
    }

    @NotNull
    public final MapboxExitProperties.PropertiesVienna getViennaExitProperties() {
        return this.viennaExitProperties;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.textAppearance) * 31) + this.mutcdExitProperties.hashCode()) * 31) + this.viennaExitProperties.hashCode();
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder().textAppearance(this.textAppearance).mutcdExitProperties(this.mutcdExitProperties).viennaExitProperties(this.viennaExitProperties);
    }

    @NotNull
    public String toString() {
        return "ManeuverExitOptions(textAppearance=" + this.textAppearance + ", mutcdExitProperties=" + this.mutcdExitProperties + ", viennaExitProperties=" + this.viennaExitProperties + ')';
    }

    private ManeuverExitOptions(@StyleRes int i7, MapboxExitProperties.PropertiesMutcd propertiesMutcd, MapboxExitProperties.PropertiesVienna propertiesVienna) {
        this.textAppearance = i7;
        this.mutcdExitProperties = propertiesMutcd;
        this.viennaExitProperties = propertiesVienna;
    }
}
