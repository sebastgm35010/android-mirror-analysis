package com.mapbox.navigation.ui.maps.internal.ui;

import android.location.Location;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions;
import com.mapbox.navigation.core.trip.session.LocationMatcherResult;
import com.mapbox.navigation.ui.base.lifecycle.UIComponent;
import com.mapbox.navigation.ui.maps.camera.NavigationCamera;
import com.mapbox.navigation.ui.maps.camera.data.MapboxNavigationViewportDataSource;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/ui/NavigationCameraComponent;", "Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;", "viewportDataSource", "Lcom/mapbox/navigation/ui/maps/camera/data/MapboxNavigationViewportDataSource;", "navigationCamera", "Lcom/mapbox/navigation/ui/maps/camera/NavigationCamera;", "(Lcom/mapbox/navigation/ui/maps/camera/data/MapboxNavigationViewportDataSource;Lcom/mapbox/navigation/ui/maps/camera/NavigationCamera;)V", "getNavigationCamera", "()Lcom/mapbox/navigation/ui/maps/camera/NavigationCamera;", "getViewportDataSource", "()Lcom/mapbox/navigation/ui/maps/camera/data/MapboxNavigationViewportDataSource;", "onAttached", "", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NavigationCameraComponent extends UIComponent {

    @NotNull
    private final NavigationCamera navigationCamera;

    @NotNull
    private final MapboxNavigationViewportDataSource viewportDataSource;

    public NavigationCameraComponent(@NotNull MapboxNavigationViewportDataSource viewportDataSource, @NotNull NavigationCamera navigationCamera) {
        Intrinsics.j(viewportDataSource, "viewportDataSource");
        Intrinsics.j(navigationCamera, "navigationCamera");
        this.viewportDataSource = viewportDataSource;
        this.navigationCamera = navigationCamera;
    }

    @NotNull
    public final NavigationCamera getNavigationCamera() {
        return this.navigationCamera;
    }

    @NotNull
    public final MapboxNavigationViewportDataSource getViewportDataSource() {
        return this.viewportDataSource;
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onAttached(mapboxNavigation);
        kotlinx.coroutines.flow.e eVarFlowRouteProgress = MapboxNavigationExtensions.flowRouteProgress(mapboxNavigation);
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f48964b;
        kotlinx.coroutines.l.d(getCoroutineScope(), emptyCoroutineContext, null, new NavigationCameraComponent$onAttached$$inlined$observe$default$1(eVarFlowRouteProgress, null, this), 2, null);
        final kotlinx.coroutines.flow.e eVarFlowLocationMatcherResult = MapboxNavigationExtensions.flowLocationMatcherResult(mapboxNavigation);
        kotlinx.coroutines.l.d(getCoroutineScope(), emptyCoroutineContext, null, new NavigationCameraComponent$onAttached$$inlined$observe$default$2(new kotlinx.coroutines.flow.e() { // from class: com.mapbox.navigation.ui.maps.internal.ui.NavigationCameraComponent$onAttached$$inlined$map$1

            /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.NavigationCameraComponent$onAttached$$inlined$map$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/f;", EasyDriveProp.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
            public static final class AnonymousClass2 implements kotlinx.coroutines.flow.f {
                final /* synthetic */ kotlinx.coroutines.flow.f $this_unsafeFlow$inlined;

                /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.NavigationCameraComponent$onAttached$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                @DebugMetadata(c = "com.mapbox.navigation.ui.maps.internal.ui.NavigationCameraComponent$onAttached$$inlined$map$1$2", f = "NavigationCameraComponent.kt", i = {}, l = {137}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(kotlinx.coroutines.flow.f fVar) {
                    this.$this_unsafeFlow$inlined = fVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.f
                @Nullable
                public Object emit(Object obj, @NotNull Continuation continuation) throws Throwable {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i7 = anonymousClass1.label;
                        if ((i7 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i7 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objC = kotlin.coroutines.intrinsics.a.c();
                    int i8 = anonymousClass1.label;
                    if (i8 == 0) {
                        ResultKt.b(obj2);
                        kotlinx.coroutines.flow.f fVar = this.$this_unsafeFlow$inlined;
                        Location enhancedLocation = ((LocationMatcherResult) obj).getEnhancedLocation();
                        anonymousClass1.label = 1;
                        if (fVar.emit(enhancedLocation, anonymousClass1) == objC) {
                            return objC;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.b(obj2);
                    }
                    return Unit.f48771a;
                }
            }

            @Override // kotlinx.coroutines.flow.e
            @Nullable
            public Object collect(@NotNull kotlinx.coroutines.flow.f fVar, @NotNull Continuation continuation) {
                Object objCollect = eVarFlowLocationMatcherResult.collect(new AnonymousClass2(fVar), continuation);
                return objCollect == kotlin.coroutines.intrinsics.a.c() ? objCollect : Unit.f48771a;
            }
        }, null, this), 2, null);
    }
}
