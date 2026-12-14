package com.mapbox.navigation.base.options;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/base/options/AlertServiceOptions;", "", "collectTunnels", "", "collectBridges", "collectRestrictedAreas", "collectMergingAreas", "(ZZZZ)V", "getCollectBridges", "()Z", "getCollectMergingAreas", "getCollectRestrictedAreas", "getCollectTunnels", "equals", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/base/options/AlertServiceOptions$Builder;", "toString", "", "Builder", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AlertServiceOptions {
    private final boolean collectBridges;
    private final boolean collectMergingAreas;
    private final boolean collectRestrictedAreas;
    private final boolean collectTunnels;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0004J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/base/options/AlertServiceOptions$Builder;", "", "()V", "collectBridges", "", "collectMergingAreas", "collectRestrictedAreas", "collectTunnels", "build", "Lcom/mapbox/navigation/base/options/AlertServiceOptions;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {
        private boolean collectMergingAreas;
        private boolean collectRestrictedAreas;
        private boolean collectTunnels = true;
        private boolean collectBridges = true;

        @NotNull
        public final AlertServiceOptions build() {
            return new AlertServiceOptions(this.collectTunnels, this.collectBridges, this.collectRestrictedAreas, this.collectMergingAreas, null);
        }

        @NotNull
        public final Builder collectBridges(boolean collectBridges) {
            this.collectBridges = collectBridges;
            return this;
        }

        @NotNull
        public final Builder collectMergingAreas(boolean collectMergingAreas) {
            this.collectMergingAreas = collectMergingAreas;
            return this;
        }

        @NotNull
        public final Builder collectRestrictedAreas(boolean collectRestrictedAreas) {
            this.collectRestrictedAreas = collectRestrictedAreas;
            return this;
        }

        @NotNull
        public final Builder collectTunnels(boolean collectTunnels) {
            this.collectTunnels = collectTunnels;
            return this;
        }
    }

    public /* synthetic */ AlertServiceOptions(boolean z6, boolean z7, boolean z8, boolean z9, DefaultConstructorMarker defaultConstructorMarker) {
        this(z6, z7, z8, z9);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(AlertServiceOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.options.AlertServiceOptions");
        }
        AlertServiceOptions alertServiceOptions = (AlertServiceOptions) other;
        return this.collectTunnels == alertServiceOptions.collectTunnels && this.collectBridges == alertServiceOptions.collectBridges && this.collectRestrictedAreas == alertServiceOptions.collectRestrictedAreas && this.collectMergingAreas == alertServiceOptions.collectMergingAreas;
    }

    public final boolean getCollectBridges() {
        return this.collectBridges;
    }

    public final boolean getCollectMergingAreas() {
        return this.collectMergingAreas;
    }

    public final boolean getCollectRestrictedAreas() {
        return this.collectRestrictedAreas;
    }

    public final boolean getCollectTunnels() {
        return this.collectTunnels;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.collectTunnels) * 31) + Boolean.hashCode(this.collectBridges)) * 31) + Boolean.hashCode(this.collectRestrictedAreas)) * 31) + Boolean.hashCode(this.collectMergingAreas);
    }

    @NotNull
    public final Builder toBuilder() {
        Builder builder = new Builder();
        builder.collectTunnels(getCollectTunnels());
        builder.collectBridges(getCollectBridges());
        builder.collectRestrictedAreas(getCollectRestrictedAreas());
        builder.collectMergingAreas(getCollectMergingAreas());
        return builder;
    }

    @NotNull
    public String toString() {
        return "AlertServiceOptions(collectTunnels='" + this.collectTunnels + "', collectBridges='" + this.collectBridges + "', collectRestrictedAreas='" + this.collectRestrictedAreas + "', collectMergingAreas='" + this.collectMergingAreas + "')";
    }

    private AlertServiceOptions(boolean z6, boolean z7, boolean z8, boolean z9) {
        this.collectTunnels = z6;
        this.collectBridges = z7;
        this.collectRestrictedAreas = z8;
        this.collectMergingAreas = z9;
    }
}
