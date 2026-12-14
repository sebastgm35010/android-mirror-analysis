package com.mapbox.navigation.base.options;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/mapbox/navigation/base/options/PredictiveCacheMapsOptions;", "", "predictiveCacheLocationOptions", "Lcom/mapbox/navigation/base/options/PredictiveCacheLocationOptions;", "minZoom", "", "maxZoom", "(Lcom/mapbox/navigation/base/options/PredictiveCacheLocationOptions;BB)V", "getMaxZoom", "()B", "getMinZoom", "getPredictiveCacheLocationOptions", "()Lcom/mapbox/navigation/base/options/PredictiveCacheLocationOptions;", "equals", "", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/base/options/PredictiveCacheMapsOptions$Builder;", "toString", "", "Builder", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PredictiveCacheMapsOptions {
    private final byte maxZoom;
    private final byte minZoom;

    @NotNull
    private final PredictiveCacheLocationOptions predictiveCacheLocationOptions;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/base/options/PredictiveCacheMapsOptions$Builder;", "", "()V", "maxZoom", "", "minZoom", "predictiveCacheLocationOptions", "Lcom/mapbox/navigation/base/options/PredictiveCacheLocationOptions;", "build", "Lcom/mapbox/navigation/base/options/PredictiveCacheMapsOptions;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @Nullable
        private PredictiveCacheLocationOptions predictiveCacheLocationOptions;
        private byte minZoom = 15;
        private byte maxZoom = 16;

        @NotNull
        public final PredictiveCacheMapsOptions build() {
            PredictiveCacheLocationOptions predictiveCacheLocationOptionsBuild = this.predictiveCacheLocationOptions;
            if (predictiveCacheLocationOptionsBuild == null) {
                predictiveCacheLocationOptionsBuild = new PredictiveCacheLocationOptions.Builder().build();
            }
            return new PredictiveCacheMapsOptions(predictiveCacheLocationOptionsBuild, this.minZoom, this.maxZoom, null);
        }

        @NotNull
        public final Builder maxZoom(byte maxZoom) {
            this.maxZoom = maxZoom;
            return this;
        }

        @NotNull
        public final Builder minZoom(byte minZoom) {
            this.minZoom = minZoom;
            return this;
        }

        @NotNull
        public final Builder predictiveCacheLocationOptions(@NotNull PredictiveCacheLocationOptions predictiveCacheLocationOptions) {
            Intrinsics.j(predictiveCacheLocationOptions, "predictiveCacheLocationOptions");
            this.predictiveCacheLocationOptions = predictiveCacheLocationOptions;
            return this;
        }
    }

    public /* synthetic */ PredictiveCacheMapsOptions(PredictiveCacheLocationOptions predictiveCacheLocationOptions, byte b7, byte b8, DefaultConstructorMarker defaultConstructorMarker) {
        this(predictiveCacheLocationOptions, b7, b8);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(PredictiveCacheMapsOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.options.PredictiveCacheMapsOptions");
        }
        PredictiveCacheMapsOptions predictiveCacheMapsOptions = (PredictiveCacheMapsOptions) other;
        return Intrinsics.e(this.predictiveCacheLocationOptions, predictiveCacheMapsOptions.predictiveCacheLocationOptions) && this.minZoom == predictiveCacheMapsOptions.minZoom && this.maxZoom == predictiveCacheMapsOptions.maxZoom;
    }

    public final byte getMaxZoom() {
        return this.maxZoom;
    }

    public final byte getMinZoom() {
        return this.minZoom;
    }

    @NotNull
    public final PredictiveCacheLocationOptions getPredictiveCacheLocationOptions() {
        return this.predictiveCacheLocationOptions;
    }

    public int hashCode() {
        return (((this.predictiveCacheLocationOptions.hashCode() * 31) + Byte.hashCode(this.minZoom)) * 31) + Byte.hashCode(this.maxZoom);
    }

    @NotNull
    public final Builder toBuilder() {
        Builder builder = new Builder();
        builder.predictiveCacheLocationOptions(getPredictiveCacheLocationOptions());
        builder.minZoom(getMinZoom());
        builder.maxZoom(getMaxZoom());
        return builder;
    }

    @NotNull
    public String toString() {
        return "PredictiveCacheMapsOptions(predictiveCacheLocationOptions=" + this.predictiveCacheLocationOptions + ", minZoom=" + ((int) this.minZoom) + ", maxZoom=" + ((int) this.maxZoom) + ')';
    }

    private PredictiveCacheMapsOptions(PredictiveCacheLocationOptions predictiveCacheLocationOptions, byte b7, byte b8) {
        this.predictiveCacheLocationOptions = predictiveCacheLocationOptions;
        this.minZoom = b7;
        this.maxZoom = b8;
    }
}
