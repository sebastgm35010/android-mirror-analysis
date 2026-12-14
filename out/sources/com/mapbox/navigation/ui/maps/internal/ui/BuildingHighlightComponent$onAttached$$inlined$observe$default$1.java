package com.mapbox.navigation.ui.maps.internal.ui;

import androidx.exifinterface.media.ExifInterface;
import com.mapbox.geojson.Point;
import com.mapbox.maps.QueriedFeature;
import com.mapbox.maps.Style;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V", "com/mapbox/navigation/ui/base/lifecycle/UIComponent$observe$1"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.ui.maps.internal.ui.BuildingHighlightComponent$onAttached$$inlined$observe$default$1", f = "BuildingHighlightComponent.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
public final class BuildingHighlightComponent$onAttached$$inlined$observe$default$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ kotlinx.coroutines.flow.e $this_observe;
    int label;
    final /* synthetic */ BuildingHighlightComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildingHighlightComponent$onAttached$$inlined$observe$default$1(kotlinx.coroutines.flow.e eVar, Continuation continuation, BuildingHighlightComponent buildingHighlightComponent) {
        super(2, continuation);
        this.$this_observe = eVar;
        this.this$0 = buildingHighlightComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new BuildingHighlightComponent$onAttached$$inlined$observe$default$1(this.$this_observe, continuation, this.this$0);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i7 = this.label;
        if (i7 == 0) {
            ResultKt.b(obj);
            kotlinx.coroutines.flow.e eVar = this.$this_observe;
            final BuildingHighlightComponent buildingHighlightComponent = this.this$0;
            kotlinx.coroutines.flow.f fVar = new kotlinx.coroutines.flow.f() { // from class: com.mapbox.navigation.ui.maps.internal.ui.BuildingHighlightComponent$onAttached$$inlined$observe$default$1.1
                @Override // kotlinx.coroutines.flow.f
                @Nullable
                public Object emit(Object obj2, @NotNull Continuation continuation) {
                    Pair pair = (Pair) obj2;
                    Point point = (Point) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
                    List<QueriedFeature> list = (List) pair.getSecond();
                    if (!list.isEmpty()) {
                        Style style = buildingHighlightComponent.map.getStyle();
                        if (style != null) {
                            buildingHighlightComponent.buildingView.highlightBuilding(style, list, buildingHighlightComponent.options);
                        }
                    } else {
                        buildingHighlightComponent.logNoBuildingsWarning(point);
                    }
                    Unit unit = Unit.f48771a;
                    kotlin.coroutines.intrinsics.a.c();
                    return unit;
                }
            };
            this.label = 1;
            if (eVar.collect(fVar, this) == objC) {
                return objC;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
        }
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((BuildingHighlightComponent$onAttached$$inlined$observe$default$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
