package com.mapbox.navigation.ui.maneuver.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010\r\u001a\u00020\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/ManeuverOptions;", "", "filterDuplicateManeuvers", "", "(Z)V", "getFilterDuplicateManeuvers", "()Z", "equals", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverOptions$Builder;", "toString", "", "Builder", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ManeuverOptions {
    private final boolean filterDuplicateManeuvers;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/ManeuverOptions$Builder;", "", "()V", "filterDuplicateManeuvers", "", "build", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverOptions;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {
        private boolean filterDuplicateManeuvers = true;

        @NotNull
        public final ManeuverOptions build() {
            return new ManeuverOptions(this.filterDuplicateManeuvers, null);
        }

        @NotNull
        public final Builder filterDuplicateManeuvers(boolean filterDuplicateManeuvers) {
            this.filterDuplicateManeuvers = filterDuplicateManeuvers;
            return this;
        }
    }

    public /* synthetic */ ManeuverOptions(boolean z6, DefaultConstructorMarker defaultConstructorMarker) {
        this(z6);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(ManeuverOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other != null) {
            return this.filterDuplicateManeuvers == ((ManeuverOptions) other).filterDuplicateManeuvers;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maneuver.model.ManeuverOptions");
    }

    public final boolean getFilterDuplicateManeuvers() {
        return this.filterDuplicateManeuvers;
    }

    public int hashCode() {
        return Boolean.hashCode(this.filterDuplicateManeuvers);
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder().filterDuplicateManeuvers(this.filterDuplicateManeuvers);
    }

    @NotNull
    public String toString() {
        return "ManeuverOptions(filterDuplicateManeuvers=" + this.filterDuplicateManeuvers + ')';
    }

    private ManeuverOptions(boolean z6) {
        this.filterDuplicateManeuvers = z6;
    }
}
