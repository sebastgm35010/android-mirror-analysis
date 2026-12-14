package com.mapbox.search.base.utils.extension;

import com.mapbox.search.common.SearchRequestException;
import com.mapbox.search.internal.bindgen.Error;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0003j\u0002`\u0004H\u0000¨\u0006\u0005"}, d2 = {"toPlatformHttpException", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lcom/mapbox/search/internal/bindgen/Error;", "Lcom/mapbox/search/base/core/CoreSearchResponseError;", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class SearchResponseErrorKt {
    @NotNull
    public static final Exception toPlatformHttpException(@NotNull Error error) {
        Intrinsics.j(error, "<this>");
        if (!(error.getTypeInfo() == Error.Type.HTTP_ERROR)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (error.getHttpError().getHttpCode() < 200) {
            return new IOException(error.getHttpError().getMessage());
        }
        String message = error.getHttpError().getMessage();
        Intrinsics.i(message, "httpError.message");
        return new SearchRequestException(message, error.getHttpError().getHttpCode(), null, 4, null);
    }
}
