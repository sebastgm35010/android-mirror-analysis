package com.mapbox.navigation.ui.maneuver.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/ManeuverError;", "", "errorMessage", "", "throwable", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getErrorMessage", "()Ljava/lang/String;", "getThrowable", "()Ljava/lang/Throwable;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ManeuverError {

    @Nullable
    private final String errorMessage;

    @Nullable
    private final Throwable throwable;

    public ManeuverError(@Nullable String str, @Nullable Throwable th) {
        this.errorMessage = str;
        this.throwable = th;
    }

    @Nullable
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    public final Throwable getThrowable() {
        return this.throwable;
    }

    public /* synthetic */ ManeuverError(String str, Throwable th, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i7 & 2) != 0 ? null : th);
    }
}
