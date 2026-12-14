package com.mapbox.navigation.core;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/core/RoutesSetSuccess;", "", "ignoredAlternatives", "", "", "Lcom/mapbox/navigation/core/RoutesSetError;", "(Ljava/util/Map;)V", "getIgnoredAlternatives", "()Ljava/util/Map;", "equals", "", "other", "hashCode", "", "toString", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoutesSetSuccess {

    @NotNull
    private final Map<String, RoutesSetError> ignoredAlternatives;

    public RoutesSetSuccess(@NotNull Map<String, RoutesSetError> ignoredAlternatives) {
        Intrinsics.j(ignoredAlternatives, "ignoredAlternatives");
        this.ignoredAlternatives = ignoredAlternatives;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RoutesSetSuccess.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other != null) {
            return Intrinsics.e(this.ignoredAlternatives, ((RoutesSetSuccess) other).ignoredAlternatives);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.RoutesSetSuccess");
    }

    @NotNull
    public final Map<String, RoutesSetError> getIgnoredAlternatives() {
        return this.ignoredAlternatives;
    }

    public int hashCode() {
        return this.ignoredAlternatives.hashCode();
    }

    @NotNull
    public String toString() {
        return "RoutesSetSuccess(ignoredAlternatives=" + this.ignoredAlternatives + ')';
    }
}
