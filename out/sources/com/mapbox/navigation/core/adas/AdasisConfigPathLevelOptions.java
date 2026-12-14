package com.mapbox.navigation.core.adas;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.mapbox.navigation.core.adas.AdasisConfigPathOptions, reason: from toString */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001fB'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0006\u0010\u0018\u001a\u00020\u0019J\r\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0002\b\u001cJ\b\u0010\u001d\u001a\u00020\u001eH\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasisConfigPathOptions;", "", "stubOptions", "Lcom/mapbox/navigation/core/adas/AdasisStubOptions;", "segmentOptions", "Lcom/mapbox/navigation/core/adas/AdasisSegmentOptions;", "profileShortOptions", "Lcom/mapbox/navigation/core/adas/AdasisProfileShortOptions;", "profileLongOptions", "Lcom/mapbox/navigation/core/adas/AdasisProfileLongOptions;", "(Lcom/mapbox/navigation/core/adas/AdasisStubOptions;Lcom/mapbox/navigation/core/adas/AdasisSegmentOptions;Lcom/mapbox/navigation/core/adas/AdasisProfileShortOptions;Lcom/mapbox/navigation/core/adas/AdasisProfileLongOptions;)V", "getProfileLongOptions", "()Lcom/mapbox/navigation/core/adas/AdasisProfileLongOptions;", "getProfileShortOptions", "()Lcom/mapbox/navigation/core/adas/AdasisProfileShortOptions;", "getSegmentOptions", "()Lcom/mapbox/navigation/core/adas/AdasisSegmentOptions;", "getStubOptions", "()Lcom/mapbox/navigation/core/adas/AdasisStubOptions;", "equals", "", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/core/adas/AdasisConfigPathOptions$Builder;", "toNativeAdasisConfigPathOptions", "Lcom/mapbox/navigator/AdasisConfigPathOptions;", "toNativeAdasisConfigPathOptions$libnavigation_core_release", "toString", "", "Builder", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class AdasisConfigPathLevelOptions {

    @NotNull
    private final ProfileLong profileLongOptions;

    @NotNull
    private final ProfileShort profileShortOptions;

    @NotNull
    private final Segment segmentOptions;

    @NotNull
    private final Stub stubOptions;

    /* JADX INFO: renamed from: com.mapbox.navigation.core.adas.AdasisConfigPathOptions$Builder */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasisConfigPathOptions$Builder;", "", "()V", "profileLongOptions", "Lcom/mapbox/navigation/core/adas/AdasisProfileLongOptions;", "profileShortOptions", "Lcom/mapbox/navigation/core/adas/AdasisProfileShortOptions;", "segmentOptions", "Lcom/mapbox/navigation/core/adas/AdasisSegmentOptions;", "stubOptions", "Lcom/mapbox/navigation/core/adas/AdasisStubOptions;", "build", "Lcom/mapbox/navigation/core/adas/AdasisConfigPathOptions;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @NotNull
        private Stub stubOptions = new Stub.Builder().build();

        @NotNull
        private Segment segmentOptions = new Segment.Builder().build();

        @NotNull
        private ProfileShort profileShortOptions = new ProfileShort.Builder().build();

        @NotNull
        private ProfileLong profileLongOptions = new ProfileLong.Builder().build();

        @NotNull
        public final AdasisConfigPathLevelOptions build() {
            return new AdasisConfigPathLevelOptions(this.stubOptions, this.segmentOptions, this.profileShortOptions, this.profileLongOptions, null);
        }

        @NotNull
        public final Builder profileLongOptions(@NotNull ProfileLong profileLongOptions) {
            Intrinsics.j(profileLongOptions, "profileLongOptions");
            this.profileLongOptions = profileLongOptions;
            return this;
        }

        @NotNull
        public final Builder profileShortOptions(@NotNull ProfileShort profileShortOptions) {
            Intrinsics.j(profileShortOptions, "profileShortOptions");
            this.profileShortOptions = profileShortOptions;
            return this;
        }

        @NotNull
        public final Builder segmentOptions(@NotNull Segment segmentOptions) {
            Intrinsics.j(segmentOptions, "segmentOptions");
            this.segmentOptions = segmentOptions;
            return this;
        }

        @NotNull
        public final Builder stubOptions(@NotNull Stub stubOptions) {
            Intrinsics.j(stubOptions, "stubOptions");
            this.stubOptions = stubOptions;
            return this;
        }
    }

    public /* synthetic */ AdasisConfigPathLevelOptions(Stub stub, Segment segment, ProfileShort profileShort, ProfileLong profileLong, DefaultConstructorMarker defaultConstructorMarker) {
        this(stub, segment, profileShort, profileLong);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(AdasisConfigPathLevelOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.adas.AdasisConfigPathOptions");
        }
        AdasisConfigPathLevelOptions adasisConfigPathLevelOptions = (AdasisConfigPathLevelOptions) other;
        if (Intrinsics.e(this.stubOptions, adasisConfigPathLevelOptions.stubOptions) && Intrinsics.e(this.segmentOptions, adasisConfigPathLevelOptions.segmentOptions) && Intrinsics.e(this.profileShortOptions, adasisConfigPathLevelOptions.profileShortOptions)) {
            return Intrinsics.e(this.profileLongOptions, adasisConfigPathLevelOptions.profileLongOptions);
        }
        return false;
    }

    @NotNull
    public final ProfileLong getProfileLongOptions() {
        return this.profileLongOptions;
    }

    @NotNull
    public final ProfileShort getProfileShortOptions() {
        return this.profileShortOptions;
    }

    @NotNull
    public final Segment getSegmentOptions() {
        return this.segmentOptions;
    }

    @NotNull
    public final Stub getStubOptions() {
        return this.stubOptions;
    }

    public int hashCode() {
        return (((((this.stubOptions.hashCode() * 31) + this.segmentOptions.hashCode()) * 31) + this.profileShortOptions.hashCode()) * 31) + this.profileLongOptions.hashCode();
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder().stubOptions(this.stubOptions).segmentOptions(this.segmentOptions).profileShortOptions(this.profileShortOptions).profileLongOptions(this.profileLongOptions);
    }

    public final /* synthetic */ com.mapbox.navigator.AdasisConfigPathOptions toNativeAdasisConfigPathOptions$libnavigation_core_release() {
        return new com.mapbox.navigator.AdasisConfigPathOptions(this.stubOptions.toNativeStub$libnavigation_core_release(), this.segmentOptions.toNativeSegment$libnavigation_core_release(), this.profileShortOptions.toNativeProfileShort$libnavigation_core_release(), this.profileLongOptions.toNativeProfileLong$libnavigation_core_release());
    }

    @NotNull
    public String toString() {
        return "AdasisConfigPathLevelOptions(stubOptions=" + this.stubOptions + ", segmentOptions=" + this.segmentOptions + ", profileShortOptions=" + this.profileShortOptions + ", profileLongOptions=" + this.profileLongOptions + ')';
    }

    private AdasisConfigPathLevelOptions(Stub stub, Segment segment, ProfileShort profileShort, ProfileLong profileLong) {
        this.stubOptions = stub;
        this.segmentOptions = segment;
        this.profileShortOptions = profileShort;
        this.profileLongOptions = profileLong;
    }
}
