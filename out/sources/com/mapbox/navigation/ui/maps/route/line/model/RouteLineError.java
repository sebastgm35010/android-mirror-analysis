package com.mapbox.navigation.ui.maps.route.line.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\rB\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u000b\u001a\u00020\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineError;", "", "errorMessage", "", "throwable", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getErrorMessage", "()Ljava/lang/String;", "getThrowable", "()Ljava/lang/Throwable;", "toMutableValue", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineError$MutableRouteLineError;", "MutableRouteLineError", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteLineError {

    @NotNull
    private final String errorMessage;

    @Nullable
    private final Throwable throwable;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u000f\u001a\u00020\u0010R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineError$MutableRouteLineError;", "", "errorMessage", "", "throwable", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getErrorMessage", "()Ljava/lang/String;", "setErrorMessage", "(Ljava/lang/String;)V", "getThrowable", "()Ljava/lang/Throwable;", "setThrowable", "(Ljava/lang/Throwable;)V", "toImmutableValue", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineError;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class MutableRouteLineError {

        @NotNull
        private String errorMessage;

        @Nullable
        private Throwable throwable;

        public MutableRouteLineError(@NotNull String errorMessage, @Nullable Throwable th) {
            Intrinsics.j(errorMessage, "errorMessage");
            this.errorMessage = errorMessage;
            this.throwable = th;
        }

        @NotNull
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        @Nullable
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final void setErrorMessage(@NotNull String str) {
            Intrinsics.j(str, "<set-?>");
            this.errorMessage = str;
        }

        public final void setThrowable(@Nullable Throwable th) {
            this.throwable = th;
        }

        @NotNull
        public final RouteLineError toImmutableValue() {
            return new RouteLineError(this.errorMessage, this.throwable);
        }
    }

    public RouteLineError(@NotNull String errorMessage, @Nullable Throwable th) {
        Intrinsics.j(errorMessage, "errorMessage");
        this.errorMessage = errorMessage;
        this.throwable = th;
    }

    @NotNull
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    public final Throwable getThrowable() {
        return this.throwable;
    }

    @NotNull
    public final MutableRouteLineError toMutableValue() {
        return new MutableRouteLineError(this.errorMessage, this.throwable);
    }
}
