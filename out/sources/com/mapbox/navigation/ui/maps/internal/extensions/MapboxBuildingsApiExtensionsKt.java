package com.mapbox.navigation.ui.maps.internal.extensions;

import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.bindgen.Expected;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer;
import com.mapbox.navigation.ui.maps.building.api.MapboxBuildingsApi;
import com.mapbox.navigation.ui.maps.building.model.BuildingError;
import com.mapbox.navigation.ui.maps.building.model.BuildingValue;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p;
import kotlinx.coroutines.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0080@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"queryBuildingToHighlight", "Lcom/mapbox/navigation/ui/maps/building/model/BuildingValue;", "Lcom/mapbox/navigation/ui/maps/building/api/MapboxBuildingsApi;", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "(Lcom/mapbox/navigation/ui/maps/building/api/MapboxBuildingsApi;Lcom/mapbox/geojson/Point;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libnavui-maps_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class MapboxBuildingsApiExtensionsKt {
    @Nullable
    public static final Object queryBuildingToHighlight(@NotNull final MapboxBuildingsApi mapboxBuildingsApi, @NotNull Point point, @NotNull Continuation<? super BuildingValue> continuation) throws BuildingError {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        mapboxBuildingsApi.queryBuildingToHighlight(point, new MapboxNavigationConsumer() { // from class: com.mapbox.navigation.ui.maps.internal.extensions.MapboxBuildingsApiExtensionsKt$queryBuildingToHighlight$2$1
            @Override // com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer
            public final void accept(@NotNull Expected<BuildingError, BuildingValue> expected) {
                Intrinsics.j(expected, "expected");
                final p pVar = qVar;
                Expected.Transformer<BuildingError, R> transformer = new Expected.Transformer() { // from class: com.mapbox.navigation.ui.maps.internal.extensions.MapboxBuildingsApiExtensionsKt$queryBuildingToHighlight$2$1.1
                    @Override // com.mapbox.bindgen.Expected.Transformer
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((BuildingError) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull BuildingError it) {
                        Intrinsics.j(it, "it");
                        p pVar2 = pVar;
                        Result.Companion companion = Result.INSTANCE;
                        pVar2.resumeWith(Result.b(ResultKt.a(it)));
                    }
                };
                final p pVar2 = qVar;
                expected.fold(transformer, new Expected.Transformer() { // from class: com.mapbox.navigation.ui.maps.internal.extensions.MapboxBuildingsApiExtensionsKt$queryBuildingToHighlight$2$1.2
                    @Override // com.mapbox.bindgen.Expected.Transformer
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((BuildingValue) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull BuildingValue it) {
                        Intrinsics.j(it, "it");
                        pVar2.resumeWith(Result.b(it));
                    }
                });
            }
        });
        qVar.w(new Function1<Throwable, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.extensions.MapboxBuildingsApiExtensionsKt$queryBuildingToHighlight$2$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Throwable th) {
                mapboxBuildingsApi.cancel();
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }
}
