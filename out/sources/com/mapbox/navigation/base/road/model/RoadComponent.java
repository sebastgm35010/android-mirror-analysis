package com.mapbox.navigation.base.road.model;

import com.mapbox.api.directions.v5.models.MapboxShield;
import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B/\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0003H\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/base/road/model/RoadComponent;", "", "text", "", bc.N, "shield", "Lcom/mapbox/api/directions/v5/models/MapboxShield;", "imageBaseUrl", "(Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/api/directions/v5/models/MapboxShield;Ljava/lang/String;)V", "getImageBaseUrl", "()Ljava/lang/String;", "getLanguage", "getShield", "()Lcom/mapbox/api/directions/v5/models/MapboxShield;", "getText", "equals", "", "other", "hashCode", "", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoadComponent {

    @Nullable
    private final String imageBaseUrl;

    @NotNull
    private final String language;

    @Nullable
    private final MapboxShield shield;

    @NotNull
    private final String text;

    public RoadComponent(@NotNull String text, @NotNull String language, @Nullable MapboxShield mapboxShield, @Nullable String str) {
        Intrinsics.j(text, "text");
        Intrinsics.j(language, "language");
        this.text = text;
        this.language = language;
        this.shield = mapboxShield;
        this.imageBaseUrl = str;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RoadComponent.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.road.model.RoadComponent");
        }
        RoadComponent roadComponent = (RoadComponent) other;
        return Intrinsics.e(this.text, roadComponent.text) && Intrinsics.e(this.language, roadComponent.language) && Intrinsics.e(this.shield, roadComponent.shield) && Intrinsics.e(this.imageBaseUrl, roadComponent.imageBaseUrl);
    }

    @Nullable
    public final String getImageBaseUrl() {
        return this.imageBaseUrl;
    }

    @NotNull
    public final String getLanguage() {
        return this.language;
    }

    @Nullable
    public final MapboxShield getShield() {
        return this.shield;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = ((this.text.hashCode() * 31) + this.language.hashCode()) * 31;
        MapboxShield mapboxShield = this.shield;
        int iHashCode2 = (iHashCode + (mapboxShield == null ? 0 : mapboxShield.hashCode())) * 31;
        String str = this.imageBaseUrl;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RoadComponent(text='" + this.text + "', language='" + this.language + "', shield=" + this.shield + ", imageBaseUrl=" + ((Object) this.imageBaseUrl) + ')';
    }

    public /* synthetic */ RoadComponent(String str, String str2, MapboxShield mapboxShield, String str3, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i7 & 4) != 0 ? null : mapboxShield, (i7 & 8) != 0 ? null : str3);
    }
}
