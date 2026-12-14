package com.mapbox.navigation.core.adas;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.mapbox.navigation.core.adas.AdasisSegmentOptions, reason: from toString */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0006\u0010\f\u001a\u00020\rJ\r\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0010J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasisSegmentOptions;", "", "options", "Lcom/mapbox/navigation/core/adas/AdasisConfigMessageOptions;", "(Lcom/mapbox/navigation/core/adas/AdasisConfigMessageOptions;)V", "getOptions", "()Lcom/mapbox/navigation/core/adas/AdasisConfigMessageOptions;", "equals", "", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/core/adas/AdasisSegmentOptions$Builder;", "toNativeSegment", "Lcom/mapbox/navigator/Segment;", "toNativeSegment$libnavigation_core_release", "toString", "", "Builder", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class Segment {

    @NotNull
    private final AdasisConfigMessageOptions options;

    /* JADX INFO: renamed from: com.mapbox.navigation.core.adas.AdasisSegmentOptions$Builder */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasisSegmentOptions$Builder;", "", "()V", "options", "Lcom/mapbox/navigation/core/adas/AdasisConfigMessageOptions;", "build", "Lcom/mapbox/navigation/core/adas/AdasisSegmentOptions;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @NotNull
        private AdasisConfigMessageOptions options = new AdasisConfigMessageOptions.Builder().build();

        @NotNull
        public final Segment build() {
            return new Segment(this.options, null);
        }

        @NotNull
        public final Builder options(@NotNull AdasisConfigMessageOptions options) {
            Intrinsics.j(options, "options");
            this.options = options;
            return this;
        }
    }

    public /* synthetic */ Segment(AdasisConfigMessageOptions adasisConfigMessageOptions, DefaultConstructorMarker defaultConstructorMarker) {
        this(adasisConfigMessageOptions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(Segment.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other != null) {
            return Intrinsics.e(this.options, ((Segment) other).options);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.adas.AdasisSegmentOptions");
    }

    @NotNull
    public final AdasisConfigMessageOptions getOptions() {
        return this.options;
    }

    public int hashCode() {
        return this.options.hashCode();
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder().options(this.options);
    }

    public final /* synthetic */ com.mapbox.navigator.Segment toNativeSegment$libnavigation_core_release() {
        return new com.mapbox.navigator.Segment(this.options.toNativeAdasisConfigMessageOptions$libnavigation_core_release());
    }

    @NotNull
    public String toString() {
        return "Segment(options=" + this.options + ')';
    }

    private Segment(AdasisConfigMessageOptions adasisConfigMessageOptions) {
        this.options = adasisConfigMessageOptions;
    }
}
