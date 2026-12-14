package com.mapbox.navigation.ui.shield.internal.api;

import com.mapbox.bindgen.Expected;
import com.mapbox.navigation.ui.shield.api.MapboxRouteShieldApi;
import com.mapbox.navigation.ui.shield.internal.model.RouteShieldToDownload;
import com.mapbox.navigation.ui.shield.model.RouteShieldCallback;
import com.mapbox.navigation.ui.shield.model.RouteShieldError;
import com.mapbox.navigation.ui.shield.model.RouteShieldResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a5\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001*\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"getRouteShieldsFromModels", "", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/shield/model/RouteShieldError;", "Lcom/mapbox/navigation/ui/shield/model/RouteShieldResult;", "Lcom/mapbox/navigation/ui/shield/api/MapboxRouteShieldApi;", "shieldsToDownload", "Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload;", "(Lcom/mapbox/navigation/ui/shield/api/MapboxRouteShieldApi;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libnavui-shield_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class MapboxRouteShieldApiExKt {
    @Nullable
    public static final Object getRouteShieldsFromModels(@NotNull MapboxRouteShieldApi mapboxRouteShieldApi, @NotNull List<? extends RouteShieldToDownload> list, @NotNull Continuation<? super List<? extends Expected<RouteShieldError, RouteShieldResult>>> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.b(continuation));
        mapboxRouteShieldApi.getRouteShieldsInternal$libnavui_shield_release(list, new RouteShieldCallback() { // from class: com.mapbox.navigation.ui.shield.internal.api.MapboxRouteShieldApiExKt$getRouteShieldsFromModels$2$1
            @Override // com.mapbox.navigation.ui.shield.model.RouteShieldCallback
            public final void onRoadShields(@NotNull List<? extends Expected<RouteShieldError, RouteShieldResult>> it) {
                Intrinsics.j(it, "it");
                safeContinuation.resumeWith(Result.b(it));
            }
        });
        Object objA = safeContinuation.a();
        if (objA == a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objA;
    }
}
