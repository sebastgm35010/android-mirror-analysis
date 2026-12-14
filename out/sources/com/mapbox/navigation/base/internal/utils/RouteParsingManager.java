package com.mapbox.navigation.base.internal.utils;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JI\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJC\u0010\f\u001a\u0002H\u0004\"\u0004\b\u0000\u0010\u00042\u0006\u0010\r\u001a\u00020\u000e2\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00112\u001c\u0010\u0012\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013H&ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/base/internal/utils/RouteParsingManager;", "", "parseAlternatives", "Lcom/mapbox/navigation/base/internal/utils/AlternativesParsingResult;", ExifInterface.GPS_DIRECTION_TRUE, "arguments", "Lcom/mapbox/navigation/base/internal/utils/AlternativesInfo;", "parsing", "Lkotlin/Function2;", "Lcom/mapbox/navigation/base/internal/utils/ParseArguments;", "Lkotlin/coroutines/Continuation;", "(Lcom/mapbox/navigation/base/internal/utils/AlternativesInfo;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseRouteResponse", "routeResponseInfo", "Lcom/mapbox/navigation/base/internal/utils/RouteResponseInfo;", "(Lcom/mapbox/navigation/base/internal/utils/RouteResponseInfo;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setPrepareForParsingAction", "", "action", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface RouteParsingManager {
    @Nullable
    <T> Object parseAlternatives(@NotNull AlternativesInfo alternativesInfo, @NotNull Function2<? super ParseArguments, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super AlternativesParsingResult<? extends T>> continuation);

    @Nullable
    <T> Object parseRouteResponse(@NotNull RouteResponseInfo routeResponseInfo, @NotNull Function2<? super ParseArguments, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation);

    void setPrepareForParsingAction(@NotNull Function1<? super Continuation<? super Unit>, ? extends Object> action);
}
