package com.mapbox.navigation.core.adas;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigator.AdasisConfigProfilelongTypeOptions;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0016B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0006\u0010\u000f\u001a\u00020\u0010J\r\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0013J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasisConfigProfileLongTypeOptions;", "", f.C, "", "lon", "trafficSign", "(ZZZ)V", "getLat", "()Z", "getLon", "getTrafficSign", "equals", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/core/adas/AdasisConfigProfileLongTypeOptions$Builder;", "toNativeAdasisConfigProfileLongTypeOptions", "Lcom/mapbox/navigator/AdasisConfigProfilelongTypeOptions;", "toNativeAdasisConfigProfileLongTypeOptions$libnavigation_core_release", "toString", "", "Builder", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class AdasisConfigProfileLongTypeOptions {
    private final boolean lat;
    private final boolean lon;
    private final boolean trafficSign;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasisConfigProfileLongTypeOptions$Builder;", "", "()V", f.C, "", "lon", "trafficSign", "build", "Lcom/mapbox/navigation/core/adas/AdasisConfigProfileLongTypeOptions;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {
        private boolean lat = true;
        private boolean lon = true;
        private boolean trafficSign;

        @NotNull
        public final AdasisConfigProfileLongTypeOptions build() {
            return new AdasisConfigProfileLongTypeOptions(this.lat, this.lon, this.trafficSign, null);
        }

        @NotNull
        public final Builder lat(boolean lat) {
            this.lat = lat;
            return this;
        }

        @NotNull
        public final Builder lon(boolean lon) {
            this.lon = lon;
            return this;
        }

        @NotNull
        public final Builder trafficSign(boolean trafficSign) {
            this.trafficSign = trafficSign;
            return this;
        }
    }

    public /* synthetic */ AdasisConfigProfileLongTypeOptions(boolean z6, boolean z7, boolean z8, DefaultConstructorMarker defaultConstructorMarker) {
        this(z6, z7, z8);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(AdasisConfigProfileLongTypeOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.adas.AdasisConfigProfileLongTypeOptions");
        }
        AdasisConfigProfileLongTypeOptions adasisConfigProfileLongTypeOptions = (AdasisConfigProfileLongTypeOptions) other;
        return this.lat == adasisConfigProfileLongTypeOptions.lat && this.lon == adasisConfigProfileLongTypeOptions.lon && this.trafficSign == adasisConfigProfileLongTypeOptions.trafficSign;
    }

    public final boolean getLat() {
        return this.lat;
    }

    public final boolean getLon() {
        return this.lon;
    }

    public final boolean getTrafficSign() {
        return this.trafficSign;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.lat) * 31) + Boolean.hashCode(this.lon)) * 31) + Boolean.hashCode(this.trafficSign);
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder().lat(this.lat).lon(this.lon).trafficSign(this.trafficSign);
    }

    public final /* synthetic */ AdasisConfigProfilelongTypeOptions toNativeAdasisConfigProfileLongTypeOptions$libnavigation_core_release() {
        return new AdasisConfigProfilelongTypeOptions(this.lat, this.lon, this.trafficSign);
    }

    @NotNull
    public String toString() {
        return "AdasisConfigProfileLongTypeOptions(lat=" + this.lat + ", lon=" + this.lon + ", trafficSign=" + this.trafficSign + ", )";
    }

    private AdasisConfigProfileLongTypeOptions(boolean z6, boolean z7, boolean z8) {
        this.lat = z6;
        this.lon = z7;
        this.trafficSign = z8;
    }
}
