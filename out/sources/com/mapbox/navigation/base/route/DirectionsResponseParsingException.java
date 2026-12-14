package com.mapbox.navigation.base.route;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/base/route/DirectionsResponseParsingException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "original", "", "(Ljava/lang/Throwable;)V", "getOriginal", "()Ljava/lang/Throwable;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DirectionsResponseParsingException extends Exception {

    @NotNull
    private final Throwable original;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DirectionsResponseParsingException(@NotNull Throwable original) {
        super(original);
        Intrinsics.j(original, "original");
        this.original = original;
    }

    @NotNull
    public final Throwable getOriginal() {
        return this.original;
    }
}
