package com.mapbox.navigation.core.adas;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0006\u0010\u0010\u001a\u00020\u0011J\r\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasisConfig;", "", "dataSendingConfig", "Lcom/mapbox/navigation/core/adas/AdasisDataSendingConfig;", "pathOptions", "Lcom/mapbox/navigation/core/adas/AdasisConfigPathOptions;", "(Lcom/mapbox/navigation/core/adas/AdasisDataSendingConfig;Lcom/mapbox/navigation/core/adas/AdasisConfigPathOptions;)V", "getDataSendingConfig", "()Lcom/mapbox/navigation/core/adas/AdasisDataSendingConfig;", "getPathOptions", "()Lcom/mapbox/navigation/core/adas/AdasisConfigPathOptions;", "equals", "", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/core/adas/AdasisConfig$Builder;", "toNativeAdasisConfig", "Lcom/mapbox/navigator/AdasisConfig;", "toNativeAdasisConfig$libnavigation_core_release", "toString", "", "Builder", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class AdasisConfig {

    @NotNull
    private final AdasisConfigDataSending dataSendingConfig;

    @NotNull
    private final AdasisConfigPathLevelOptions pathOptions;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasisConfig$Builder;", "", "dataSendingConfig", "Lcom/mapbox/navigation/core/adas/AdasisDataSendingConfig;", "(Lcom/mapbox/navigation/core/adas/AdasisDataSendingConfig;)V", "pathOptions", "Lcom/mapbox/navigation/core/adas/AdasisConfigPathOptions;", "build", "Lcom/mapbox/navigation/core/adas/AdasisConfig;", "pathsOptions", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @NotNull
        private final AdasisConfigDataSending dataSendingConfig;

        @NotNull
        private AdasisConfigPathLevelOptions pathOptions;

        public Builder(@NotNull AdasisConfigDataSending dataSendingConfig) {
            Intrinsics.j(dataSendingConfig, "dataSendingConfig");
            this.dataSendingConfig = dataSendingConfig;
            this.pathOptions = new AdasisConfigPathLevelOptions.Builder().build();
        }

        @NotNull
        public final AdasisConfig build() {
            return new AdasisConfig(this.dataSendingConfig, this.pathOptions, null);
        }

        @NotNull
        public final Builder pathOptions(@NotNull AdasisConfigPathLevelOptions pathsOptions) {
            Intrinsics.j(pathsOptions, "pathsOptions");
            this.pathOptions = pathsOptions;
            return this;
        }
    }

    public /* synthetic */ AdasisConfig(AdasisConfigDataSending adasisConfigDataSending, AdasisConfigPathLevelOptions adasisConfigPathLevelOptions, DefaultConstructorMarker defaultConstructorMarker) {
        this(adasisConfigDataSending, adasisConfigPathLevelOptions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(AdasisConfig.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.adas.AdasisConfig");
        }
        AdasisConfig adasisConfig = (AdasisConfig) other;
        if (Intrinsics.e(this.dataSendingConfig, adasisConfig.dataSendingConfig)) {
            return Intrinsics.e(this.pathOptions, adasisConfig.pathOptions);
        }
        return false;
    }

    @NotNull
    public final AdasisConfigDataSending getDataSendingConfig() {
        return this.dataSendingConfig;
    }

    @NotNull
    public final AdasisConfigPathLevelOptions getPathOptions() {
        return this.pathOptions;
    }

    public int hashCode() {
        return (this.dataSendingConfig.hashCode() * 31) + this.pathOptions.hashCode();
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder(this.dataSendingConfig).pathOptions(this.pathOptions);
    }

    public final /* synthetic */ com.mapbox.navigator.AdasisConfig toNativeAdasisConfig$libnavigation_core_release() {
        return new com.mapbox.navigator.AdasisConfig(this.dataSendingConfig.toNativeAdasisConfigDataSending$libnavigation_core_release(), this.pathOptions.toNativeAdasisConfigPathOptions$libnavigation_core_release());
    }

    @NotNull
    public String toString() {
        return "AdasisConfig(dataSendingConfig=" + this.dataSendingConfig + ", pathOptions=" + this.pathOptions + ')';
    }

    private AdasisConfig(AdasisConfigDataSending adasisConfigDataSending, AdasisConfigPathLevelOptions adasisConfigPathLevelOptions) {
        this.dataSendingConfig = adasisConfigDataSending;
        this.pathOptions = adasisConfigPathLevelOptions;
    }
}
