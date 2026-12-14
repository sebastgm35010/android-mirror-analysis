package com.mapbox.navigation.ui.maps.internal.ui;

import androidx.exifinterface.media.ExifInterface;
import com.mapbox.maps.Style;
import com.mapbox.navigation.base.road.model.Road;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.ui.maps.internal.extensions.MapboxStyleEx;
import com.mapbox.navigation.ui.shield.api.MapboxRouteShieldApi;
import com.mapbox.navigation.utils.internal.android.ViewExKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V", "com/mapbox/navigation/ui/base/lifecycle/UIComponent$observe$1"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.ui.maps.internal.ui.RoadNameComponent$onAttached$$inlined$observe$default$1", f = "RoadNameComponent.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
public final class RoadNameComponent$onAttached$$inlined$observe$default$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ MapboxNavigation $mapboxNavigation$inlined;
    final /* synthetic */ kotlinx.coroutines.flow.e $this_observe;
    int label;
    final /* synthetic */ RoadNameComponent this$0;

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.RoadNameComponent$onAttached$$inlined$observe$default$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/f;", EasyDriveProp.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "com/mapbox/navigation/ui/base/lifecycle/UIComponent$observe$1$invokeSuspend$$inlined$collect$1"}, k = 1, mv = {1, 5, 1})
    public static final class AnonymousClass1 implements kotlinx.coroutines.flow.f {
        final /* synthetic */ MapboxNavigation $mapboxNavigation$inlined;
        final /* synthetic */ RoadNameComponent this$0;

        /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.RoadNameComponent$onAttached$$inlined$observe$default$1$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        @DebugMetadata(c = "com.mapbox.navigation.ui.maps.internal.ui.RoadNameComponent$onAttached$$inlined$observe$default$1$1", f = "RoadNameComponent.kt", i = {0}, l = {141}, m = "emit", n = {"this"}, s = {"L$0"})
        public static final class C01751 extends ContinuationImpl {
            Object L$0;
            int label;
            /* synthetic */ Object result;

            public C01751(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass1.this.emit(null, this);
            }
        }

        public AnonymousClass1(RoadNameComponent roadNameComponent, MapboxNavigation mapboxNavigation) {
            this.this$0 = roadNameComponent;
            this.$mapboxNavigation$inlined = mapboxNavigation;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0014  */
        @Override // kotlinx.coroutines.flow.f
        @Nullable
        public Object emit(Object obj, @NotNull Continuation continuation) throws Throwable {
            C01751 c01751;
            AnonymousClass1 anonymousClass1;
            if (continuation instanceof C01751) {
                c01751 = (C01751) continuation;
                int i7 = c01751.label;
                if ((i7 & Integer.MIN_VALUE) != 0) {
                    c01751.label = i7 - Integer.MIN_VALUE;
                } else {
                    c01751 = new C01751(continuation);
                }
            } else {
                c01751 = new C01751(continuation);
            }
            C01751 c01752 = c01751;
            Object routeShields = c01752.result;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i8 = c01752.label;
            if (i8 == 0) {
                ResultKt.b(routeShields);
                Pair pair = (Pair) obj;
                Style style = (Style) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
                Road road = (Road) pair.getSecond();
                if (style == null || road == null || !this.this$0.isRoadNameAvailable(road)) {
                    ViewExKt.setVisible(this.this$0.roadNameView, false);
                } else {
                    ViewExKt.setVisible(this.this$0.roadNameView, true);
                    this.this$0.roadNameView.renderRoadName(road);
                    RoadNameComponent roadNameComponent = this.this$0;
                    MapboxRouteShieldApi mapboxRouteShieldApi = roadNameComponent.routeShieldApi;
                    String userId = MapboxStyleEx.getUserId(style);
                    String styleId = MapboxStyleEx.getStyleId(style);
                    String accessToken = this.$mapboxNavigation$inlined.getNavigationOptions().getAccessToken();
                    c01752.L$0 = this;
                    c01752.label = 1;
                    routeShields = roadNameComponent.getRouteShields(mapboxRouteShieldApi, road, userId, styleId, accessToken, c01752);
                    if (routeShields == objC) {
                        return objC;
                    }
                    anonymousClass1 = this;
                }
                return Unit.f48771a;
            }
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            anonymousClass1 = (AnonymousClass1) c01752.L$0;
            ResultKt.b(routeShields);
            anonymousClass1.this$0.roadNameView.renderRoadNameWith((List) routeShields);
            return Unit.f48771a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoadNameComponent$onAttached$$inlined$observe$default$1(kotlinx.coroutines.flow.e eVar, Continuation continuation, RoadNameComponent roadNameComponent, MapboxNavigation mapboxNavigation) {
        super(2, continuation);
        this.$this_observe = eVar;
        this.this$0 = roadNameComponent;
        this.$mapboxNavigation$inlined = mapboxNavigation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RoadNameComponent$onAttached$$inlined$observe$default$1(this.$this_observe, continuation, this.this$0, this.$mapboxNavigation$inlined);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i7 = this.label;
        if (i7 == 0) {
            ResultKt.b(obj);
            kotlinx.coroutines.flow.e eVar = this.$this_observe;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$mapboxNavigation$inlined);
            this.label = 1;
            if (eVar.collect(anonymousClass1, this) == objC) {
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
        return ((RoadNameComponent$onAttached$$inlined$observe$default$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
