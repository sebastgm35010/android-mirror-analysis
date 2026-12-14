package com.mapbox.navigation.core.adas;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\r\u001a\u00020\u0005H\u0016J\u0006\u0010\u000e\u001a\u00020\u000fJ\r\u0010\u0010\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0012J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasisConfigMessageOptions;", "", "enable", "", "radiusMeters", "", "(ZI)V", "getEnable", "()Z", "getRadiusMeters", "()I", "equals", "other", "hashCode", "toBuilder", "Lcom/mapbox/navigation/core/adas/AdasisConfigMessageOptions$Builder;", "toNativeAdasisConfigMessageOptions", "Lcom/mapbox/navigator/AdasisConfigMessageOptions;", "toNativeAdasisConfigMessageOptions$libnavigation_core_release", "toString", "", "Builder", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class AdasisConfigMessageOptions {
    private final boolean enable;
    private final int radiusMeters;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasisConfigMessageOptions$Builder;", "", "()V", "enable", "", "radiusMeters", "", "build", "Lcom/mapbox/navigation/core/adas/AdasisConfigMessageOptions;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {
        private boolean enable = true;
        private int radiusMeters = 2000;

        @NotNull
        public final AdasisConfigMessageOptions build() {
            return new AdasisConfigMessageOptions(this.enable, this.radiusMeters, null);
        }

        @NotNull
        public final Builder enable(boolean enable) {
            this.enable = enable;
            return this;
        }

        @NotNull
        public final Builder radiusMeters(int radiusMeters) {
            this.radiusMeters = radiusMeters;
            return this;
        }
    }

    public /* synthetic */ AdasisConfigMessageOptions(boolean z6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(z6, i7);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(AdasisConfigMessageOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.adas.AdasisConfigMessageOptions");
        }
        AdasisConfigMessageOptions adasisConfigMessageOptions = (AdasisConfigMessageOptions) other;
        return this.enable == adasisConfigMessageOptions.enable && this.radiusMeters == adasisConfigMessageOptions.radiusMeters;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getRadiusMeters() {
        return this.radiusMeters;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.enable) * 31) + this.radiusMeters;
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder().enable(this.enable).radiusMeters(this.radiusMeters);
    }

    public final /* synthetic */ com.mapbox.navigator.AdasisConfigMessageOptions toNativeAdasisConfigMessageOptions$libnavigation_core_release() {
        return new com.mapbox.navigator.AdasisConfigMessageOptions(this.enable, this.radiusMeters);
    }

    @NotNull
    public String toString() {
        return "AdasisConfigMessageOptions(enable=" + this.enable + ", radiusMeters=" + this.radiusMeters + ')';
    }

    private AdasisConfigMessageOptions(boolean z6, int i7) {
        this.enable = z6;
        this.radiusMeters = i7;
    }
}
