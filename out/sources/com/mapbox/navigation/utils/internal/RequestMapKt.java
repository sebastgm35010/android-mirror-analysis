package com.mapbox.navigation.utils.internal;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a:\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\t¨\u0006\n"}, d2 = {"cancelRequest", "", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/mapbox/navigation/utils/internal/RequestMap;", "requestId", "", "tag", "", "cancellationFn", "Lkotlin/Function1;", "libnavigation-util_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class RequestMapKt {
    public static final <T> void cancelRequest(@NotNull RequestMap<T> requestMap, long j7, @NotNull String tag, @NotNull Function1<? super T, Unit> cancellationFn) {
        Intrinsics.j(requestMap, "<this>");
        Intrinsics.j(tag, "tag");
        Intrinsics.j(cancellationFn, "cancellationFn");
        T tRemove = requestMap.remove(j7);
        if (tRemove != null) {
            cancellationFn.invoke(tRemove);
            return;
        }
        LoggerProviderKt.logW("Trying to cancel non-existing route request with id '" + j7 + '\'', tag);
    }
}
