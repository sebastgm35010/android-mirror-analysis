package com.mapbox.navigation.core.trip.session;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/mapbox/navigation/core/trip/session/NativeSetRouteError;", "Lcom/mapbox/navigation/core/trip/session/NativeSetRouteResult;", "error", "", "(Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "", "toString", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NativeSetRouteError extends NativeSetRouteResult {

    @NotNull
    private final String error;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeSetRouteError(@NotNull String error) {
        super(null);
        Intrinsics.j(error, "error");
        this.error = error;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(NativeSetRouteError.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other != null) {
            return Intrinsics.e(this.error, ((NativeSetRouteError) other).error);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.trip.session.NativeSetRouteError");
    }

    @NotNull
    public final String getError() {
        return this.error;
    }

    public int hashCode() {
        return this.error.hashCode();
    }

    @NotNull
    public String toString() {
        return "NativeSetRouteError(error='" + this.error + "')";
    }
}
