package com.mapbox.navigation.core.trip.session;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mapbox/navigation/core/trip/session/NativeStatusProcessingError;", "", "cause", "(Ljava/lang/Throwable;)V", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
final class NativeStatusProcessingError extends Throwable {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeStatusProcessingError(@NotNull Throwable cause) {
        super("Error processing native status update", cause);
        Intrinsics.j(cause, "cause");
    }
}
