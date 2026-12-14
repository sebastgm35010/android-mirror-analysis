package com.mapbox.navigation.ui.speedlimit.internal;

import android.content.Context;
import androidx.annotation.StyleRes;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions;
import com.mapbox.navigation.core.trip.session.LocationMatcherResult;
import com.mapbox.navigation.ui.base.lifecycle.UIComponent;
import com.mapbox.navigation.ui.speedlimit.api.MapboxSpeedLimitApi;
import com.mapbox.navigation.ui.speedlimit.model.SpeedLimitFormatter;
import com.mapbox.navigation.ui.speedlimit.view.MapboxSpeedLimitView;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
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
@Deprecated(message = "The component cannot render user's current speed", replaceWith = @ReplaceWith(expression = "SpeedInfoComponent", imports = {"SpeedInfoComponent"}))
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B+\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/ui/speedlimit/internal/SpeedLimitComponent;", "Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;", TtmlNode.TAG_STYLE, "", "textAppearance", "speedLimitView", "Lcom/mapbox/navigation/ui/speedlimit/view/MapboxSpeedLimitView;", "speedLimitApi", "Lcom/mapbox/navigation/ui/speedlimit/api/MapboxSpeedLimitApi;", "(IILcom/mapbox/navigation/ui/speedlimit/view/MapboxSpeedLimitView;Lcom/mapbox/navigation/ui/speedlimit/api/MapboxSpeedLimitApi;)V", "getSpeedLimitApi", "()Lcom/mapbox/navigation/ui/speedlimit/api/MapboxSpeedLimitApi;", "getSpeedLimitView", "()Lcom/mapbox/navigation/ui/speedlimit/view/MapboxSpeedLimitView;", "getStyle", "()I", "getTextAppearance", "onAttached", "", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "libnavui-speedlimit_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SpeedLimitComponent extends UIComponent {

    @NotNull
    private final MapboxSpeedLimitApi speedLimitApi;

    @NotNull
    private final MapboxSpeedLimitView speedLimitView;
    private final int style;
    private final int textAppearance;

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.speedlimit.internal.SpeedLimitComponent$onAttached$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.speedlimit.internal.SpeedLimitComponent$onAttached$1", f = "SpeedLimitComponent.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigation $mapboxNavigation;
        int label;
        final /* synthetic */ SpeedLimitComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MapboxNavigation mapboxNavigation, SpeedLimitComponent speedLimitComponent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$mapboxNavigation = mapboxNavigation;
            this.this$0 = speedLimitComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$mapboxNavigation, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                e eVarFlowLocationMatcherResult = MapboxNavigationExtensions.flowLocationMatcherResult(this.$mapboxNavigation);
                final SpeedLimitComponent speedLimitComponent = this.this$0;
                f fVar = new f() { // from class: com.mapbox.navigation.ui.speedlimit.internal.SpeedLimitComponent$onAttached$1$invokeSuspend$$inlined$collect$1
                    @Override // kotlinx.coroutines.flow.f
                    @Nullable
                    public Object emit(LocationMatcherResult locationMatcherResult, @NotNull Continuation<? super Unit> continuation) {
                        speedLimitComponent.getSpeedLimitView().render(speedLimitComponent.getSpeedLimitApi().updateSpeedLimit(locationMatcherResult.getSpeedLimit()));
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
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public /* synthetic */ SpeedLimitComponent(int i7, int i8, MapboxSpeedLimitView mapboxSpeedLimitView, MapboxSpeedLimitApi mapboxSpeedLimitApi, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i9 & 8) != 0) {
            Context context = mapboxSpeedLimitView.getContext();
            Intrinsics.i(context, "class SpeedLimitComponen…      }\n        }\n    }\n}");
            mapboxSpeedLimitApi = new MapboxSpeedLimitApi(new SpeedLimitFormatter(context));
        }
        this(i7, i8, mapboxSpeedLimitView, mapboxSpeedLimitApi);
    }

    @NotNull
    public final MapboxSpeedLimitApi getSpeedLimitApi() {
        return this.speedLimitApi;
    }

    @NotNull
    public final MapboxSpeedLimitView getSpeedLimitView() {
        return this.speedLimitView;
    }

    public final int getStyle() {
        return this.style;
    }

    public final int getTextAppearance() {
        return this.textAppearance;
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onAttached(mapboxNavigation);
        this.speedLimitView.updateStyle(this.style);
        MapboxSpeedLimitView mapboxSpeedLimitView = this.speedLimitView;
        mapboxSpeedLimitView.setTextAppearance(mapboxSpeedLimitView.getContext(), this.textAppearance);
        l.d(getCoroutineScope(), null, null, new AnonymousClass1(mapboxNavigation, this, null), 3, null);
    }

    public SpeedLimitComponent(@StyleRes int i7, @StyleRes int i8, @NotNull MapboxSpeedLimitView speedLimitView, @NotNull MapboxSpeedLimitApi speedLimitApi) {
        Intrinsics.j(speedLimitView, "speedLimitView");
        Intrinsics.j(speedLimitApi, "speedLimitApi");
        this.style = i7;
        this.textAppearance = i8;
        this.speedLimitView = speedLimitView;
        this.speedLimitApi = speedLimitApi;
    }
}
