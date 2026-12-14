package com.mapbox.navigation.ui.maneuver.model;

import com.mapbox.api.directions.v5.models.MapboxShield;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0016B'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u00020\u0003H\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/RoadShieldComponentNode;", "Lcom/mapbox/navigation/ui/maneuver/model/ComponentNode;", "text", "", "shieldUrl", "mapboxShield", "Lcom/mapbox/api/directions/v5/models/MapboxShield;", "(Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/api/directions/v5/models/MapboxShield;)V", "getMapboxShield", "()Lcom/mapbox/api/directions/v5/models/MapboxShield;", "getShieldUrl", "()Ljava/lang/String;", "getText", "equals", "", "other", "", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/ui/maneuver/model/RoadShieldComponentNode$Builder;", "toString", "Builder", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoadShieldComponentNode implements ComponentNode {

    @Nullable
    private final MapboxShield mapboxShield;

    @Nullable
    private final String shieldUrl;

    @NotNull
    private final String text;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\u0003\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0005\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/RoadShieldComponentNode$Builder;", "", "()V", "mapboxShield", "Lcom/mapbox/api/directions/v5/models/MapboxShield;", "shieldUrl", "", "text", "build", "Lcom/mapbox/navigation/ui/maneuver/model/RoadShieldComponentNode;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @Nullable
        private MapboxShield mapboxShield;

        @Nullable
        private String shieldUrl;

        @NotNull
        private String text = "";

        @NotNull
        public final RoadShieldComponentNode build() {
            return new RoadShieldComponentNode(this.text, this.shieldUrl, this.mapboxShield, null);
        }

        @NotNull
        public final Builder mapboxShield(@Nullable MapboxShield mapboxShield) {
            this.mapboxShield = mapboxShield;
            return this;
        }

        @NotNull
        public final Builder shieldUrl(@Nullable String shieldUrl) {
            this.shieldUrl = shieldUrl;
            return this;
        }

        @NotNull
        public final Builder text(@NotNull String text) {
            Intrinsics.j(text, "text");
            this.text = text;
            return this;
        }
    }

    public /* synthetic */ RoadShieldComponentNode(String str, String str2, MapboxShield mapboxShield, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, mapboxShield);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RoadShieldComponentNode.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maneuver.model.RoadShieldComponentNode");
        }
        RoadShieldComponentNode roadShieldComponentNode = (RoadShieldComponentNode) other;
        return Intrinsics.e(this.text, roadShieldComponentNode.text) && Intrinsics.e(this.shieldUrl, roadShieldComponentNode.shieldUrl) && Intrinsics.e(this.mapboxShield, roadShieldComponentNode.mapboxShield);
    }

    @Nullable
    public final MapboxShield getMapboxShield() {
        return this.mapboxShield;
    }

    @Nullable
    public final String getShieldUrl() {
        return this.shieldUrl;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.shieldUrl;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        MapboxShield mapboxShield = this.mapboxShield;
        return iHashCode2 + (mapboxShield != null ? mapboxShield.hashCode() : 0);
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder().text(this.text).shieldUrl(this.shieldUrl).mapboxShield(this.mapboxShield);
    }

    @NotNull
    public String toString() {
        return "RoadShieldComponentNode(text='" + this.text + "', shieldUrl=" + ((Object) this.shieldUrl) + ", mapboxShield=" + this.mapboxShield + ')';
    }

    private RoadShieldComponentNode(String str, String str2, MapboxShield mapboxShield) {
        this.text = str;
        this.shieldUrl = str2;
        this.mapboxShield = mapboxShield;
    }

    /* synthetic */ RoadShieldComponentNode(String str, String str2, MapboxShield mapboxShield, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i7 & 2) != 0 ? null : str2, (i7 & 4) != 0 ? null : mapboxShield);
    }
}
