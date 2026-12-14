package com.mapbox.navigation.ui.speedlimit.internal;

import android.view.View;
import com.mapbox.navigation.base.formatter.DistanceFormatterOptions;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions;
import com.mapbox.navigation.core.trip.session.LocationMatcherResult;
import com.mapbox.navigation.ui.base.lifecycle.UIComponent;
import com.mapbox.navigation.ui.speedlimit.api.MapboxSpeedInfoApi;
import com.mapbox.navigation.ui.speedlimit.model.MapboxSpeedInfoOptions;
import com.mapbox.navigation.ui.speedlimit.view.MapboxSpeedInfoView;
import com.mapbox.navigation.ui.utils.internal.Provider;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/ui/speedlimit/internal/SpeedInfoComponent;", "Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;", "speedInfoView", "Lcom/mapbox/navigation/ui/speedlimit/view/MapboxSpeedInfoView;", "speedInfoOptions", "Lcom/mapbox/navigation/ui/speedlimit/model/MapboxSpeedInfoOptions;", "distanceFormatterOptions", "Lcom/mapbox/navigation/base/formatter/DistanceFormatterOptions;", "speedInfoApi", "Lcom/mapbox/navigation/ui/speedlimit/api/MapboxSpeedInfoApi;", "contractProvider", "Lcom/mapbox/navigation/ui/utils/internal/Provider;", "Lcom/mapbox/navigation/ui/speedlimit/internal/SpeedInfoComponentContract;", "(Lcom/mapbox/navigation/ui/speedlimit/view/MapboxSpeedInfoView;Lcom/mapbox/navigation/ui/speedlimit/model/MapboxSpeedInfoOptions;Lcom/mapbox/navigation/base/formatter/DistanceFormatterOptions;Lcom/mapbox/navigation/ui/speedlimit/api/MapboxSpeedInfoApi;Lcom/mapbox/navigation/ui/utils/internal/Provider;)V", "onAttached", "", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "libnavui-speedlimit_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SpeedInfoComponent extends UIComponent {

    @NotNull
    private final Provider<SpeedInfoComponentContract> contractProvider;

    @NotNull
    private final DistanceFormatterOptions distanceFormatterOptions;

    @NotNull
    private final MapboxSpeedInfoApi speedInfoApi;

    @NotNull
    private final MapboxSpeedInfoOptions speedInfoOptions;

    @NotNull
    private final MapboxSpeedInfoView speedInfoView;

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.speedlimit.internal.SpeedInfoComponent$onAttached$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.speedlimit.internal.SpeedInfoComponent$onAttached$2", f = "SpeedInfoComponent.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigation $mapboxNavigation;
        int label;
        final /* synthetic */ SpeedInfoComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(MapboxNavigation mapboxNavigation, SpeedInfoComponent speedInfoComponent, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$mapboxNavigation = mapboxNavigation;
            this.this$0 = speedInfoComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.$mapboxNavigation, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                e eVarFlowLocationMatcherResult = MapboxNavigationExtensions.flowLocationMatcherResult(this.$mapboxNavigation);
                final SpeedInfoComponent speedInfoComponent = this.this$0;
                f fVar = new f() { // from class: com.mapbox.navigation.ui.speedlimit.internal.SpeedInfoComponent$onAttached$2$invokeSuspend$$inlined$collect$1
                    @Override // kotlinx.coroutines.flow.f
                    @Nullable
                    public Object emit(LocationMatcherResult locationMatcherResult, @NotNull Continuation<? super Unit> continuation) {
                        speedInfoComponent.speedInfoView.render(MapboxSpeedInfoApi.updatePostedAndCurrentSpeed$default(speedInfoComponent.speedInfoApi, locationMatcherResult, speedInfoComponent.distanceFormatterOptions, null, 4, null));
                        return Unit.f48771a;
                    }
                };
                this.label = 1;
                if (eVarFlowLocationMatcherResult.collect(fVar, this) == objC) {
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
            return ((AnonymousClass2) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public /* synthetic */ SpeedInfoComponent(MapboxSpeedInfoView mapboxSpeedInfoView, MapboxSpeedInfoOptions mapboxSpeedInfoOptions, DistanceFormatterOptions distanceFormatterOptions, MapboxSpeedInfoApi mapboxSpeedInfoApi, Provider provider, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(mapboxSpeedInfoView, mapboxSpeedInfoOptions, distanceFormatterOptions, (i7 & 8) != 0 ? new MapboxSpeedInfoApi() : mapboxSpeedInfoApi, (i7 & 16) != 0 ? new Provider() { // from class: com.mapbox.navigation.ui.speedlimit.internal.b
            @Override // com.mapbox.navigation.ui.utils.internal.Provider
            public final Object get() {
                return SpeedInfoComponent.m2266_init_$lambda0();
            }
        } : provider);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    public static final SpeedInfoComponentContract m2266_init_$lambda0() {
        return new MapboxSpeedInfoComponentContract();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onAttached$lambda-1, reason: not valid java name */
    public static final void m2267onAttached$lambda1(SpeedInfoComponent this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.contractProvider.get().onSpeedInfoClicked(this$0.speedInfoView.getSpeedInfo());
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onAttached(mapboxNavigation);
        this.speedInfoView.applyOptions(this.speedInfoOptions);
        this.speedInfoView.setOnClickListener(new View.OnClickListener() { // from class: com.mapbox.navigation.ui.speedlimit.internal.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SpeedInfoComponent.m2267onAttached$lambda1(this.f45483b, view);
            }
        });
        l.d(getCoroutineScope(), null, null, new AnonymousClass2(mapboxNavigation, this, null), 3, null);
    }

    public SpeedInfoComponent(@NotNull MapboxSpeedInfoView speedInfoView, @NotNull MapboxSpeedInfoOptions speedInfoOptions, @NotNull DistanceFormatterOptions distanceFormatterOptions, @NotNull MapboxSpeedInfoApi speedInfoApi, @NotNull Provider<SpeedInfoComponentContract> contractProvider) {
        Intrinsics.j(speedInfoView, "speedInfoView");
        Intrinsics.j(speedInfoOptions, "speedInfoOptions");
        Intrinsics.j(distanceFormatterOptions, "distanceFormatterOptions");
        Intrinsics.j(speedInfoApi, "speedInfoApi");
        Intrinsics.j(contractProvider, "contractProvider");
        this.speedInfoView = speedInfoView;
        this.speedInfoOptions = speedInfoOptions;
        this.distanceFormatterOptions = distanceFormatterOptions;
        this.speedInfoApi = speedInfoApi;
        this.contractProvider = contractProvider;
    }
}
