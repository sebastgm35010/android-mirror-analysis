package com.mapbox.navigation.core.adas;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigator.Profileshort;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.mapbox.navigation.core.adas.AdasisProfileShortOptions, reason: from toString */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0006\u0010\u0010\u001a\u00020\u0011J\r\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasisProfileShortOptions;", "", "options", "Lcom/mapbox/navigation/core/adas/AdasisConfigMessageOptions;", "profileOptions", "Lcom/mapbox/navigation/core/adas/AdasisConfigProfileShortTypeOptions;", "(Lcom/mapbox/navigation/core/adas/AdasisConfigMessageOptions;Lcom/mapbox/navigation/core/adas/AdasisConfigProfileShortTypeOptions;)V", "getOptions", "()Lcom/mapbox/navigation/core/adas/AdasisConfigMessageOptions;", "getProfileOptions", "()Lcom/mapbox/navigation/core/adas/AdasisConfigProfileShortTypeOptions;", "equals", "", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/core/adas/AdasisProfileShortOptions$Builder;", "toNativeProfileShort", "Lcom/mapbox/navigator/Profileshort;", "toNativeProfileShort$libnavigation_core_release", "toString", "", "Builder", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class ProfileShort {

    @NotNull
    private final AdasisConfigMessageOptions options;

    @NotNull
    private final AdasisConfigProfileShortTypeOptions profileOptions;

    /* JADX INFO: renamed from: com.mapbox.navigation.core.adas.AdasisProfileShortOptions$Builder */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasisProfileShortOptions$Builder;", "", "()V", "options", "Lcom/mapbox/navigation/core/adas/AdasisConfigMessageOptions;", "profileOptions", "Lcom/mapbox/navigation/core/adas/AdasisConfigProfileShortTypeOptions;", "build", "Lcom/mapbox/navigation/core/adas/AdasisProfileShortOptions;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @NotNull
        private AdasisConfigMessageOptions options = new AdasisConfigMessageOptions.Builder().build();

        @NotNull
        private AdasisConfigProfileShortTypeOptions profileOptions = new AdasisConfigProfileShortTypeOptions.Builder().build();

        @NotNull
        public final ProfileShort build() {
            return new ProfileShort(this.options, this.profileOptions, null);
        }

        @NotNull
        public final Builder options(@NotNull AdasisConfigMessageOptions options) {
            Intrinsics.j(options, "options");
            this.options = options;
            return this;
        }

        @NotNull
        public final Builder profileOptions(@NotNull AdasisConfigProfileShortTypeOptions profileOptions) {
            Intrinsics.j(profileOptions, "profileOptions");
            this.profileOptions = profileOptions;
            return this;
        }
    }

    public /* synthetic */ ProfileShort(AdasisConfigMessageOptions adasisConfigMessageOptions, AdasisConfigProfileShortTypeOptions adasisConfigProfileShortTypeOptions, DefaultConstructorMarker defaultConstructorMarker) {
        this(adasisConfigMessageOptions, adasisConfigProfileShortTypeOptions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(ProfileShort.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.adas.AdasisProfileShortOptions");
        }
        ProfileShort profileShort = (ProfileShort) other;
        if (Intrinsics.e(this.options, profileShort.options)) {
            return Intrinsics.e(this.profileOptions, profileShort.profileOptions);
        }
        return false;
    }

    @NotNull
    public final AdasisConfigMessageOptions getOptions() {
        return this.options;
    }

    @NotNull
    public final AdasisConfigProfileShortTypeOptions getProfileOptions() {
        return this.profileOptions;
    }

    public int hashCode() {
        return (this.options.hashCode() * 31) + this.profileOptions.hashCode();
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder().options(this.options).profileOptions(this.profileOptions);
    }

    public final /* synthetic */ Profileshort toNativeProfileShort$libnavigation_core_release() {
        return new Profileshort(this.options.toNativeAdasisConfigMessageOptions$libnavigation_core_release(), this.profileOptions.toNativeAdasisConfigProfileShortTypeOptions$libnavigation_core_release());
    }

    @NotNull
    public String toString() {
        return "ProfileShort(options=" + this.options + ", profileOptions=" + this.profileOptions + ')';
    }

    private ProfileShort(AdasisConfigMessageOptions adasisConfigMessageOptions, AdasisConfigProfileShortTypeOptions adasisConfigProfileShortTypeOptions) {
        this.options = adasisConfigMessageOptions;
        this.profileOptions = adasisConfigProfileShortTypeOptions;
    }
}
