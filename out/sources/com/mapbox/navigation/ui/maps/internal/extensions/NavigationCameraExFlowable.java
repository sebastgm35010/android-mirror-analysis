package com.mapbox.navigation.ui.maps.internal.extensions;

import c1.r;
import c1.t;
import com.mapbox.navigation.ui.maps.camera.NavigationCamera;
import com.mapbox.navigation.ui.maps.camera.state.NavigationCameraState;
import com.mapbox.navigation.ui.maps.camera.state.NavigationCameraStateChangedObserver;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/NavigationCamera;", "Lkotlinx/coroutines/flow/e;", "Lcom/mapbox/navigation/ui/maps/camera/state/NavigationCameraState;", "flowNavigationCameraState", "(Lcom/mapbox/navigation/ui/maps/camera/NavigationCamera;)Lkotlinx/coroutines/flow/e;", "libnavui-maps_release"}, k = 2, mv = {1, 5, 1})
@JvmName(name = "NavigationCameraExFlowable")
public final class NavigationCameraExFlowable {

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.extensions.NavigationCameraExFlowable$flowNavigationCameraState$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc1/t;", "Lcom/mapbox/navigation/ui/maps/camera/state/NavigationCameraState;", "", "<anonymous>", "(Lc1/t;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.internal.extensions.NavigationCameraExFlowable$flowNavigationCameraState$1", f = "NavigationCameraFlowable.kt", i = {}, l = {17}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<t, Continuation<? super Unit>, Object> {
        final /* synthetic */ NavigationCamera $this_flowNavigationCameraState;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(NavigationCamera navigationCamera, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_flowNavigationCameraState = navigationCamera;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_flowNavigationCameraState, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull t tVar, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(tVar, continuation)).invokeSuspend(Unit.f48771a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                final t tVar = (t) this.L$0;
                final NavigationCameraStateChangedObserver navigationCameraStateChangedObserver = new NavigationCameraStateChangedObserver() { // from class: com.mapbox.navigation.ui.maps.internal.extensions.a
                    @Override // com.mapbox.navigation.ui.maps.camera.state.NavigationCameraStateChangedObserver
                    public final void onNavigationCameraStateChanged(NavigationCameraState navigationCameraState) {
                        tVar.m(navigationCameraState);
                    }
                };
                this.$this_flowNavigationCameraState.registerNavigationCameraStateChangeObserver(navigationCameraStateChangedObserver);
                final NavigationCamera navigationCamera = this.$this_flowNavigationCameraState;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.extensions.NavigationCameraExFlowable.flowNavigationCameraState.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m2126invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m2126invoke() {
                        navigationCamera.unregisterNavigationCameraStateChangeObserver(navigationCameraStateChangedObserver);
                    }
                };
                this.label = 1;
                if (r.a(tVar, function0, this) == objC) {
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
    }

    @NotNull
    public static final e flowNavigationCameraState(@NotNull NavigationCamera navigationCamera) {
        Intrinsics.j(navigationCamera, "<this>");
        return g.d(new AnonymousClass1(navigationCamera, null));
    }
}
