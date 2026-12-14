package com.mapbox.common.location.compat;

import com.mapbox.common.location.LocationError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mapbox/common/location/compat/LocationEngineException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "error", "Lcom/mapbox/common/location/LocationError;", "(Lcom/mapbox/common/location/LocationError;)V", "getError", "()Lcom/mapbox/common/location/LocationError;", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LocationEngineException extends Exception {

    @NotNull
    private final LocationError error;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationEngineException(@NotNull LocationError error) {
        super(error.getMessage());
        Intrinsics.j(error, "error");
        this.error = error;
    }

    @NotNull
    public final LocationError getError() {
        return this.error;
    }
}
