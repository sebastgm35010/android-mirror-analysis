package com.mapbox.navigation.base.options;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/base/options/PredictiveCacheNavigationOptions;", "", "predictiveCacheLocationOptions", "Lcom/mapbox/navigation/base/options/PredictiveCacheLocationOptions;", "(Lcom/mapbox/navigation/base/options/PredictiveCacheLocationOptions;)V", "getPredictiveCacheLocationOptions", "()Lcom/mapbox/navigation/base/options/PredictiveCacheLocationOptions;", "equals", "", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/base/options/PredictiveCacheNavigationOptions$Builder;", "toString", "", "Builder", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PredictiveCacheNavigationOptions {

    @NotNull
    private final PredictiveCacheLocationOptions predictiveCacheLocationOptions;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/base/options/PredictiveCacheNavigationOptions$Builder;", "", "()V", "predictiveCacheLocationOptions", "Lcom/mapbox/navigation/base/options/PredictiveCacheLocationOptions;", "build", "Lcom/mapbox/navigation/base/options/PredictiveCacheNavigationOptions;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @Nullable
        private PredictiveCacheLocationOptions predictiveCacheLocationOptions;

        @NotNull
        public final PredictiveCacheNavigationOptions build() {
            PredictiveCacheLocationOptions predictiveCacheLocationOptionsBuild = this.predictiveCacheLocationOptions;
            if (predictiveCacheLocationOptionsBuild == null) {
                predictiveCacheLocationOptionsBuild = new PredictiveCacheLocationOptions.Builder().build();
            }
            return new PredictiveCacheNavigationOptions(predictiveCacheLocationOptionsBuild, null);
        }

        @NotNull
        public final Builder predictiveCacheLocationOptions(@NotNull PredictiveCacheLocationOptions predictiveCacheLocationOptions) {
            Intrinsics.j(predictiveCacheLocationOptions, "predictiveCacheLocationOptions");
            this.predictiveCacheLocationOptions = predictiveCacheLocationOptions;
            return this;
        }
    }

    public /* synthetic */ PredictiveCacheNavigationOptions(PredictiveCacheLocationOptions predictiveCacheLocationOptions, DefaultConstructorMarker defaultConstructorMarker) {
        this(predictiveCacheLocationOptions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(PredictiveCacheNavigationOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other != null) {
            return Intrinsics.e(this.predictiveCacheLocationOptions, ((PredictiveCacheNavigationOptions) other).predictiveCacheLocationOptions);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.options.PredictiveCacheNavigationOptions");
    }

    @NotNull
    public final PredictiveCacheLocationOptions getPredictiveCacheLocationOptions() {
        return this.predictiveCacheLocationOptions;
    }

    public int hashCode() {
        return this.predictiveCacheLocationOptions.hashCode();
    }

    @NotNull
    public final Builder toBuilder() {
        Builder builder = new Builder();
        builder.predictiveCacheLocationOptions(getPredictiveCacheLocationOptions());
        return builder;
    }

    @NotNull
    public String toString() {
        return "PredictiveCacheNavigationOptions(predictiveCacheLocationOptions=" + this.predictiveCacheLocationOptions + ')';
    }

    private PredictiveCacheNavigationOptions(PredictiveCacheLocationOptions predictiveCacheLocationOptions) {
        this.predictiveCacheLocationOptions = predictiveCacheLocationOptions;
    }
}
